package com.chen.controller;

import cn.hutool.core.util.IdUtil;
import com.chen.bo.ResponseData;
import com.chen.config.CreateProgressConfig;
import com.chen.config.GlobalConfig;
import com.chen.config.ImageUploadConfig;
import com.chen.entity.*;
import com.chen.entity.extend.GoodsExtend;
import com.chen.entity.extend.SkuSpecExtend;
import com.chen.mapper.extend.*;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("goods")
public class GoodsController {
    
    Logger logger = LoggerFactory.getLogger(GoodsController.class);
    
    @Autowired
    PromotionMapperExtend promotionMapper;
    
    @Autowired
    GoodsAttentionMapperExtend goodsAttentionMapper;
    
    @Autowired
    SkuPriceMapperExtend skuPriceMapper;
    
    @Autowired
    SkuSpecMapperExtend skuSpecMapper;
    
    @Autowired
    ImageMapperExtend imageMapper;
    
    @Autowired
    GoodsMapperExtend goodsMapper;
    
    @Autowired
    ShopMapperExtend shopMapper;
    
    @RequestMapping("goods_create_item_list")
    public ResponseData goods_create_item_list() {
        
        List<Object> result_data_list = new ArrayList<>();
    
        CreateProgressConfig title_item = new CreateProgressConfig();
        title_item.setTitle("商品标题");
        title_item.setParam("title");
        title_item.setRequired(true);
        result_data_list.add(title_item);
        
        CreateProgressConfig phone_item = new CreateProgressConfig();
        
        phone_item.setTitle("商品价格");
        phone_item.setParam("price");
        phone_item.setRequired(true);
        result_data_list.add(phone_item);
        
        CreateProgressConfig brand_item = new CreateProgressConfig();
        
        brand_item.setTitle("经营品牌");
        brand_item.setParam("brand");
        brand_item.setRequired(false);
        result_data_list.add(brand_item);
        
        CreateProgressConfig tag_item = new CreateProgressConfig();
        
        tag_item.setTitle("商品标签");
        tag_item.setParam("tags");
        tag_item.setRequired(false);
        result_data_list.add(tag_item);
        
        return ResponseData.success(result_data_list);
    }
    
    @RequestMapping(value = "get_create_progress", method = RequestMethod.GET)
    public ResponseData get_create_progress(User user) { //maybe first init goods
        
        ArrayList progress_list = new ArrayList();
        
        GoodsExtend goods = goodsMapper.select_progress_goods(user);
        
        boolean is_first_init_goods = false;
        if (goods == null) { //init goods
            is_first_init_goods = true;
            
            goods = new GoodsExtend();
            goods.setShop_id(user.getUser_id());
            
            String goods_id = IdUtil.getSnowflake(1, 1).nextIdStr();
            goods.setGoods_id(goods_id);
            
            String cover_id = IdUtil.getSnowflake(1, 1).nextIdStr();
            goods.setCover_id(cover_id);
            
            String banner_id = IdUtil.getSnowflake(1, 1).nextIdStr();
            goods.setBanner_id(banner_id);
            
            String detail_image_id = IdUtil.getSnowflake(1, 1).nextIdStr();
            goods.setDetail_image_id(detail_image_id);
            
            String video_id = IdUtil.getSnowflake(1, 1).nextIdStr();
            goods.setVideo_id(video_id);
            
            String category_id = IdUtil.getSnowflake(1, 1).nextIdStr();
            goods.setCategory_id(category_id);
            
            String comment__id = IdUtil.getSnowflake(1, 1).nextIdStr();
            goods.setComment_id(comment__id);
            
            goodsMapper.insertSelective(goods);
        }
        
        //title & stock
        CreateProgressConfig info_item = new CreateProgressConfig();
        
        info_item.setTitle("商品信息");
        info_item.setRequired(true);
        progress_list.add(info_item);
        
        //title
        if (StringUtils.isEmpty(goods.getTitle()) || StringUtils.isEmpty(goods.getPrice())) {
            info_item.setFinished(false);
        } else {
            info_item.setFinished(true);
        }
        
        List<Image> banner_list = new ArrayList<>();
        List<Image> detail_list = new ArrayList<>();
        List<Image> video_list = new ArrayList<>();
        
        if (is_first_init_goods == false) {
            Image cover_image = imageMapper.selectImageBy_id(goods.getCover_id());
            goods.setCover_image(cover_image);
            
            //banner_list
            banner_list = imageMapper.selectImageListBy_id(goods.getBanner_id());
            goods.setBanner_list(banner_list);
            
            //detail_list
            detail_list = imageMapper.selectImageListBy_id(goods.getDetail_image_id());
            goods.setDetail_image_list(detail_list);
            
            //video
            video_list = imageMapper.selectImageListBy_id(goods.getVideo_id());
            goods.setVideo_list(video_list);
        }
        
        //商品图片和视频
        CreateProgressConfig image_video_item_progress = new CreateProgressConfig();
        
        image_video_item_progress.setTitle("商品图片和视频");
        image_video_item_progress.setRequired(true);
        progress_list.add(image_video_item_progress);
        
        if (goods.getCover_image() != null && banner_list.size() > 0 && detail_list.size() > 0) {
            image_video_item_progress.setFinished(true);
        } else {
            image_video_item_progress.setFinished(false);
        }
        
        //sku
        CreateProgressConfig sku_item_progress = new CreateProgressConfig();
        
        sku_item_progress.setTitle("商品规格");
        sku_item_progress.setRequired(false);
        progress_list.add(sku_item_progress);
        
        List<SkuSpecExtend> sku_spec_list = skuSpecMapper.selectByGoods_id(goods.getGoods_id());
        List<SkuPrice> skuPriceList = skuPriceMapper.selectByGoods_id(goods.getGoods_id());
        
        goods.setSku_price_list(skuPriceList);
        goods.setSku_spec_list(sku_spec_list);
        
        if (sku_spec_list.size() > 0 && skuPriceList.size() > 0) {
            sku_item_progress.setFinished(true);
        } else {
            sku_item_progress.setFinished(false);
        }
        
        //attention
        CreateProgressConfig attention_item = new CreateProgressConfig();
        
        attention_item.setTitle("注意事项");
        attention_item.setRequired(false);
        progress_list.add(attention_item);
        
        List<GoodsAttention> attention_list = goodsAttentionMapper.selectByGoods_id(goods.getGoods_id());
        goods.setAttention_list(attention_list);
        
        if (attention_list.size() > 0) {
            attention_item.setFinished(true);
        } else {
            attention_item.setFinished(false);
        }
        
        //------------image section_list----------
        
        //sections
        ArrayList<Object> image_section_list = new ArrayList<>();
    
        ImageUploadConfig cover_section_progress = new ImageUploadConfig();
        
        cover_section_progress.setTitle("商品封面");
        cover_section_progress.setRequired(true);
        cover_section_progress.setMax_select_count(1);
        cover_section_progress.setImage_id(goods.getCover_id());
        if (goods.getCover_image() != null) {
            cover_section_progress.setImage_list(List.of(goods.getCover_image()));
        }
    
        ImageUploadConfig banner_section_progress = new ImageUploadConfig();
        
        banner_section_progress.setTitle("商品图片");
        banner_section_progress.setRequired(true);
        banner_section_progress.setImage_id(goods.getBanner_id());
        banner_section_progress.setMax_select_count(GlobalConfig.max_upload_image);
        banner_section_progress.setImage_list(banner_list);
    
        ImageUploadConfig detail_section_progress = new ImageUploadConfig();
        
        detail_section_progress.setTitle("商品详情图片");
        detail_section_progress.setRequired(true);
        detail_section_progress.setImage_id(goods.getDetail_image_id());
        detail_section_progress.setMax_select_count(9);
        detail_section_progress.setImage_list(detail_list);
    
        ImageUploadConfig video_section_progress = new ImageUploadConfig();
        video_section_progress.setTitle("商品视频");
        video_section_progress.setImage_id(goods.getVideo_id());
        video_section_progress.setRequired(false);
        video_section_progress.setImage_list(video_list);
        video_section_progress.setMax_select_count(GlobalConfig.max_upload_image);
    
        image_section_list.add(cover_section_progress);
        image_section_list.add(banner_section_progress);
        image_section_list.add(detail_section_progress);
        image_section_list.add(video_section_progress);

//        if (goods.getDetail_vc_type() == 0) { //video
//
//        } else if (goods.getDetail_vc_type() == 1) { //image
//
//        } else if (goods.getDetail_vc_type() == 2) { //traditional
//
//        }
        
        HashMap<Object, Object> result_map = new HashMap<>();
        
        result_map.put("goods", goods);
        result_map.put("progress_list", progress_list);
        result_map.put("image_section_list", image_section_list);
        return ResponseData.success(result_map);
    }
    
    @RequestMapping("finish_goods_create")
    public ResponseData finish_goods_create(String goods_id) {
        
        Goods goods = new Goods();
        goods.setGoods_id(goods_id);
        goods.setStatus(1);
        goods.setProgress(100);
        goodsMapper.updateSelectiveBy_id(goods);
        
        return ResponseData.success("商品创建成功");
    }
    
    @RequestMapping("goods_detail")
    public ResponseData goods_detail(String goods_id) {
        
        GoodsExtend goods = goodsMapper.selectByGoods_id(goods_id);
        
        if (goods_id == null || goods == null) {
            return ResponseData.error("商品不存在或已下架");
        }
        
        Shop shop = shopMapper.selectShopBy_id(goods.getShop_id());
        goods.setShop(shop);
        
        goods.setBanner_list(imageMapper.selectImageListBy_id(goods.getBanner_id()));
        goods.setDetail_image_list(imageMapper.selectImageListBy_id(goods.getDetail_image_id()));
        
        goods.setCover_image(imageMapper.selectImageBy_id(goods.getCover_id()));

//		goods.setPromotion_list(promotionMapper.selectByGoods_id(goods_id));
        
        goods.setAttention_list(goodsAttentionMapper.selectByGoods_id(goods_id));
        
        goods.setSku_spec_list(skuSpecMapper.selectByGoods_id(goods_id));
        
        // 这个地方 只查询是否存在s k u, 具体到 sku_view 再查询
        goods.setSku_price_list(skuPriceMapper.selectByGoods_id(goods_id));
        
        return ResponseData.success(goods);
    }
    
    @RequestMapping(value = "insert_sku_spec", method = RequestMethod.GET)
    public ResponseData insert_sku_spec(String sku_list_str) throws Exception {
        
        Type type = new TypeToken<List<SkuSpec>>() {
        }.getType();
        List<SkuSpec> list = new Gson().fromJson(sku_list_str, type);
        
        if (list != null && list.size() > 0) {
            SkuSpec spec = list.get(0);
            skuSpecMapper.deleteByGoods_id(spec.getGoods_id());
            skuSpecMapper.insertBatch(list);
        }
        return ResponseData.success();
    }
    
    @RequestMapping(value = "insert_sku_price", method = RequestMethod.GET)
    public ResponseData insert_sku_price(String sku_price_str) throws Exception {
        
        Type type = new TypeToken<List<SkuPrice>>() {
        }.getType();
        List<SkuPrice> list = new Gson().fromJson(sku_price_str, type);
        
        if (list != null && list.size() > 0) {
            
            SkuPrice price = list.get(0);
            int lowest = Integer.parseInt(price.getPrice());
            int stock = 0;
            for (SkuPrice item : list) {
                int p = Integer.parseInt(item.getPrice());
                stock += Integer.parseInt(item.getStock());
                if (p < lowest) {
                    lowest = p;
                }
            }
            
            Goods goods = new Goods();
            goods.setGoods_id(price.getGoods_id());
            goods.setStock(stock + "");
            
            int judge = Integer.parseInt(price.getPrice());
            if (lowest == judge) { //价格都一样
                goods.setPrice(lowest + "");
                goodsMapper.updateSelectiveBy_id(goods);
            } else { //价格不一样 (xx起)
                goods.setPrice(lowest + "元起");
                goodsMapper.updateSelectiveBy_id(goods);
            }
            
            skuPriceMapper.deleteByGoods_id(price.getGoods_id());
            skuPriceMapper.insertBatch(list);
        }
        
        return ResponseData.success();
    }
    
    @RequestMapping("sku_list")
    public ResponseData sku_list(String goods_id) {
        
        if (goods_id == null || goods_id.length() == 0) {
            return ResponseData.error("参数错误");
        }
        
        GoodsExtend goods = goodsMapper.selectByGoods_id(goods_id);
        
        if (goods == null) {
            return ResponseData.error("商品不存在");
        }
        goods.setCover_image(imageMapper.selectImageBy_id(goods.getCover_id()));
        
        goods.setSku_spec_list(skuSpecMapper.selectByGoods_id(goods_id));
        goods.setSku_price_list(skuPriceMapper.selectByGoods_id(goods_id));
        
        return ResponseData.success(goods);
    }
    
    @RequestMapping(value = "update_goods_info", method = RequestMethod.GET)
    public ResponseData update_goods_info(Goods goods) {
        
        if (StringUtils.isEmpty(goods.getShop_id()) || StringUtils.isEmpty(goods.getGoods_id())) {
            return ResponseData.error("id不能为空");
        }
        
        goodsMapper.updateSelectiveBy_id(goods);
        
        return ResponseData.success("更新成功");
    }
}
