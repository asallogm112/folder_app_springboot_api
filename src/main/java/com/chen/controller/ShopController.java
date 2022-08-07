package com.chen.controller;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.extra.pinyin.PinyinUtil;
import com.alibaba.fastjson.serializer.IntegerCodec;
import com.chen.bo.ResponseData;
import com.chen.config.CreateProgressConfig;
import com.chen.config.GlobalConfig;
import com.chen.config.ImageUploadConfig;
import com.chen.entity.*;
import com.chen.entity.extend.*;
import com.chen.mapper.extend.*;
import org.elasticsearch.client.RestHighLevelClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

@RestController
@RequestMapping("shop")
public class ShopController {
    
    Logger logger = LoggerFactory.getLogger(this.getClass());
    
    @Autowired
    ShopMapperExtend shopMapper;
    
    @Autowired
    ImageMapperExtend imageMapper;
    
    @Autowired
    GoodsMapperExtend goodsMapper;
    
    @Autowired
    ShopCategoryMapperExtend shopCategoryMapper;
    
    @Autowired
    MomentMapperExtend momentMapper;
    
    @Autowired
    PromotionMapperExtend promotionMapper;
    
    @Autowired
    GoodsAttentionMapperExtend goodsAttentionMapper;
    
    @Autowired
    UserMapperExtend userMapper;
    
    @Autowired
    SkuPriceMapperExtend skuPriceMapper;
    
    @Autowired
    SkuSpecMapperExtend skuSpecMapper;
    
    @Autowired
    UserFollowingMapperExtend followingMapper;
    
    @Autowired
    ShopBulletinMapperExtend bulletinMapper;
    
    @Autowired
    RestHighLevelClient esClient;
    
    @Autowired
    ApplyShopMapperExtend applyMapper;
    
    Lock apply_lock = new ReentrantLock(true);
    
    @RequestMapping("submit_apply_shop")
    public ResponseData submit_apply_shop(ApplyShop applyShop, HttpServletRequest request) {
        
        if (StringUtils.isEmpty(applyShop.getPhone())) {
            
            return ResponseData.error("手机号不能为空");
        }
        apply_lock.lock();
        
        applyShop.setCreate_timestamp((int) (System.currentTimeMillis() / 1000));
        
        String ip = request.getHeader("x-forwarded-for");
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        applyShop.setIp(ip);
        
        try {
            applyMapper.insertSelective(applyShop);
        } catch (Exception e) {
            logger.error("{}{}", "商铺入驻申请失败", e.getMessage());
            return ResponseData.error("您已提交过,请勿重复提交");
        } finally {
            apply_lock.unlock();
        }
        
        Executors.newSingleThreadScheduledExecutor().schedule(new Runnable() {
            @Override
            public void run() {
                ShopController.this.init_shop(applyShop.getUser_id(), applyShop.getPhone());
            }
        }, 12, TimeUnit.SECONDS);
        
        return ResponseData.success("申请成功, 稍后会有工作人员联系您");
    }
    
    @RequestMapping("init_shop")
    public ResponseData init_shop(String user_id, String phone) {
        
        if (!StringUtils.isEmpty(user_id)) {
            ShopExtend exists = shopMapper.selectShopBy_id(user_id);
            if (exists != null) {
                return ResponseData.error("店铺已经存在");
            }
        }
        
        //创建一个用户
        if (StringUtils.isEmpty(user_id)) {
            
            User user = userMapper.selectByPhone(phone);
            if (user == null) {
                user = new User();
                user_id = GlobalConfig.getSlowFlake().nextIdStr();
                user.setUser_id(user_id);
                user.setPhone(phone);
                
                user.setNickname("用户" + RandomUtil.randomString(4) + phone.substring(9));
                int result = userMapper.insertSelective(user);
                if (result <= 0) {
                    logger.error("初始化店铺,注册用户失败");
                }
            }
        }
    
        ApplyShop applyShop = applyMapper.selectById(phone);
    
        Shop shop = new Shop();
        BeanUtils.copyProperties(applyShop, shop);
        shop.setId(null); //auto increment
    
        if (user_id == null) {
            user_id = GlobalConfig.getSlowFlake().nextIdStr();
        }
        shop.setUser_id(user_id);
        shop.setShop_id(user_id);
        shop.setPhone(phone);
        shop.setNum_code(RandomUtil.randomInt(1001, 1999) + "");
        
        shop.setCreate_timestamp((int) (System.currentTimeMillis()/1000));
    
        String vr_image_id = GlobalConfig.getSlowFlake().nextIdStr();
        shop.setVr_image_id(vr_image_id);
    
        String vr_video_id = GlobalConfig.getSlowFlake().nextIdStr();
        shop.setVr_video_id(vr_video_id);
        
        String banner_id = GlobalConfig.getSlowFlake().nextIdStr();
        shop.setBanner_id(banner_id);
        
        String avatar_id = GlobalConfig.getSlowFlake().nextIdStr();
        shop.setAvatar_id(avatar_id);
        
        String video_id = GlobalConfig.getSlowFlake().nextIdStr();
        shop.setVideo_id(video_id);
        
        String scene_id = GlobalConfig.getSlowFlake().nextIdStr();
        shop.setScene_id(scene_id);
        
        String license_id = GlobalConfig.getSlowFlake().nextIdStr();
        shop.setLicense_id(license_id);
        
        String bulletin_id = GlobalConfig.getSlowFlake().nextIdStr();
        shop.setBulletin_id(bulletin_id);
        
        shopMapper.insertSelective(shop);
        
        return ResponseData.success("初始化成功");
    }
    
    @RequestMapping("shop_create_item_list")
    public ResponseData shop_create_item_list() {
        
        List<Object> result_data_list = new ArrayList<>();
        
        //avatar
        CreateProgressConfig avatar_item = new CreateProgressConfig();
        avatar_item.setTitle("店铺头像");
        avatar_item.setParam("avatar_id");
        avatar_item.setRequired(true);
        result_data_list.add(avatar_item);
        
        //title
        CreateProgressConfig title_item = new CreateProgressConfig();
        title_item.setTitle("店铺名称");
        title_item.setParam("name");
        title_item.setRequired(true);
        result_data_list.add(title_item);
        
        CreateProgressConfig phone_item = new CreateProgressConfig();
        phone_item.setTitle("联系电话");
        phone_item.setParam("phone");
        phone_item.setRequired(true);
        result_data_list.add(phone_item);
        
        CreateProgressConfig brand_item = new CreateProgressConfig();
        brand_item.setTitle("经营品牌");
        brand_item.setParam("brand");
        result_data_list.add(brand_item);
        
        CreateProgressConfig time_item = new CreateProgressConfig();
        time_item.setTitle("营业时间");
        time_item.setParam("business_hours");
        result_data_list.add(time_item);
        
        CreateProgressConfig tag_item = new CreateProgressConfig();
        tag_item.setTitle("标签");
        tag_item.setParam("tags");
        result_data_list.add(tag_item);
        
        CreateProgressConfig num_code = new CreateProgressConfig();
        num_code.setTitle("店铺搜索码");
        num_code.setParam("num_code");
        result_data_list.add(num_code);
        
        return ResponseData.success(result_data_list);
    }
    
    @RequestMapping(value = "get_create_progress", method = RequestMethod.GET)
    public ResponseData get_create_progress(User user) {
        
        ShopExtend shop = shopMapper.selectShopBy_id(user.getUser_id());
        
        shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));
        
        ArrayList progress_list = new ArrayList();
        
        //row 1
        CreateProgressConfig info_item = new CreateProgressConfig();
        progress_list.add(info_item);
        
        info_item.setTitle("店铺信息");
        info_item.setRequired(true);
        
        if (StringUtils.isEmpty(shop.getName()) == false && StringUtils.isEmpty(shop.getPhone()) == false) {
            info_item.setFinished(true);
        } else {
            info_item.setFinished(false);
        }
        
        Double latitude = shop.getLatitude(); //step 2
        String address = shop.getAddress();
        
        //row 2
        CreateProgressConfig location_item = new CreateProgressConfig();
        progress_list.add(location_item);
        location_item.setTitle("店铺位置");
        location_item.setRequired(true);
        
        if (latitude != null && StringUtils.isEmpty(address) == false) {
            location_item.setFinished(true);
        } else {
            location_item.setFinished(false);
        }
    
        //vr
        String vr_id = shop.getVr_image_id(); //step 3
        List<Image> vr_image_list = imageMapper.selectImageListBy_id(vr_id);
    
        //banner
        String banner_id = shop.getBanner_id(); //step 3
        List<Image> banner_list = imageMapper.selectImageListBy_id(banner_id);
        
        //video
        String video_id = shop.getVideo_id();
        List<Image> video_list = imageMapper.selectImageListBy_id(video_id);
        
        //scene
        String scene_id = shop.getScene_id();
        List<Image> scene_list = imageMapper.selectImageListBy_id(scene_id);
        
        //row 3
        CreateProgressConfig scene_item = new CreateProgressConfig();
        progress_list.add(scene_item);
        scene_item.setTitle("店铺实景和视频");
        scene_item.setRequired(true);
        
        if (banner_list.size() > 0 && scene_list.size() > 0) {
            scene_item.setFinished(true);
        } else {
            scene_item.setFinished(false);
        }
        
        //upload image_section_list
        ArrayList<Object> image_section_list = new ArrayList<>();
    
        ImageUploadConfig section_vr = new ImageUploadConfig();
        image_section_list.add(section_vr);
        
        section_vr.setTitle("全景图片");
        section_vr.setRequired(false);
        section_vr.setImage_id(vr_id);
        section_vr.setImage_list(vr_image_list);
    
        //门头照
        ImageUploadConfig section_1 = new ImageUploadConfig();
        image_section_list.add(section_1);
        
        section_1.setTitle("门头照");
        section_1.setRequired(true);
        section_1.setImage_id(banner_id);
        section_1.setImage_list(banner_list);
        
        //实景图片
        ImageUploadConfig section_2 = new ImageUploadConfig();
        image_section_list.add(section_2);
        
        section_2.setTitle("实景图片");
        section_2.setRequired(true);
        section_2.setImage_id(scene_id);
        section_2.setImage_list(scene_list);
        
        //实景视频 section
        ImageUploadConfig section_3 = new ImageUploadConfig();
        image_section_list.add(section_3);
        
        section_3.setTitle("实景视频");
        section_3.setRequired(false);
        section_3.setImage_id(video_id);
        section_3.setImage_list(video_list);
        
        section_3.setMax_select_count(GlobalConfig.max_upload_video);
        
        HashMap<Object, Object> result = new HashMap<>();
        if (StringUtils.isEmpty(shop.getProvince())) {
            shop.setProvince("江苏省");
        }
        if (StringUtils.isEmpty(shop.getCity())) {
            shop.setCity("常州市");
        }
        if (StringUtils.isEmpty(shop.getArea())) {
            shop.setArea("");
        }
        result.put("shop", shop);
        result.put("image_section_list", image_section_list);
        result.put("progress_list", progress_list);
        
        return ResponseData.success(result);
    }
    
    @RequestMapping("finish_shop_create")
    public ResponseData finish_shop_create(String shop_id, int status) {
        //创建店铺(1)  创建中(0) 关闭店铺(-1) 注销店铺(-10)
        ShopExtend shop = shopMapper.selectShopBy_id(shop_id);
        
        Shop to_update = new Shop();
        to_update.setShop_id(shop_id);
        to_update.setStatus(status);
        
        if (StringUtils.isEmpty(shop.getFirst_letters())) {
            to_update.setFirst_letters(PinyinUtil.getFirstLetter(shop.getName(), ""));
            to_update.setFull_letters(PinyinUtil.getPinyin(shop.getName(), ""));
        }
        
        shopMapper.updateSelectiveBy_id(to_update);
        
        //发布一条 入驻 动态
        
        Moment moment = new Moment();
        moment.setMoment_id(GlobalConfig.getSlowFlake().nextIdStr());
        moment.setTitle("欢迎 " + shop.getName() + " 今天正式入驻APP ");
        moment.setLatitude(shop.getLatitude());
        moment.setLongitude(shop.getLongitude());
        moment.setLocation(shop.getArea() + shop.getAddress());
        moment.setImage_id(shop.getScene_id());

//		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
//		moment.setCreate_date(format.format(new Date()));
        
        momentMapper.insertSelective(moment);
        
        return ResponseData.success("操作成功");
    }
    
    @RequestMapping(value = "shop_info", method = RequestMethod.GET)
    public ResponseData shop_info(String shop_id) {
        
        if (StringUtils.isEmpty(shop_id)) {
            return ResponseData.error("参数错误");
        }
        ShopExtend shop = shopMapper.selectShopBy_id(shop_id);
        if (shop == null) {
            return ResponseData.error("参数错误或数据已删除");
        }
        
        shop.setBanner_list(imageMapper.selectImageListBy_id(shop.getBanner_id()));
        
        //Airbnb
        Image image = new Image();
        // black theme:
        // https://z1.muscache.cn/pictures/carson/carson-1588844822307/original/80224586-f201-416d-a83b-3ef393e8ea3e.jpg
        // red theme:
        // https://z1.muscache.cn/pictures/carson/carson-1612777106481/original/2655e9a8-c478-4020-a5cd-76efba4986ec.jpg
        image.setImage_url_large("https://z1.muscache.cn/pictures/carson/carson-1588844822307/original/80224586-f201-416d-a83b-3ef393e8ea3e.jpg");
        image.setImage_url_small("https://z1.muscache.cn/pictures/carson/carson-1588844822307/original/80224586-f201-416d-a83b-3ef393e8ea3e.jpg");
        //end Airbnb
        
        shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));
        shop.setCategory_list(shopCategoryMapper.selectByShop_id(shop.getShop_id()));
        shop.setMoments_count(momentMapper.selectCountById(shop.getShop_id()));
        
        ShopBulletinExtend bulletin = bulletinMapper.selectByShop_id(shop.getShop_id());
        if (bulletin != null && bulletin.getCover_id() != null) {
            bulletin.setCover_image(imageMapper.selectImageBy_id(bulletin.getCover_id()));
        }
        
        if (bulletin != null && bulletin.getImage_id() != null) {
            bulletin.setDetail_image(imageMapper.selectImageBy_id(bulletin.getImage_id()));
        }
        
        if (bulletin != null && bulletin.getVideo_id() != null) {
            bulletin.setDetail_video(imageMapper.selectImageBy_id(bulletin.getVideo_id()));
        }
        shop.setBulletin(bulletin);
        
        shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));
        
        // all goods
        List<GoodsExtend> goods_list = goodsMapper.selectByShop_id(shop.getShop_id());
        shop.setGoods_list(goods_list); // 所有商品
        
        Map<String, ShopCategoryExtend> temp_category_map = new HashMap<>(); // 临时存放到map里
        
        for (ShopCategoryExtend shopCategory : shop.getCategory_list()) {
            
            temp_category_map.put(shopCategory.getCategory_id(), shopCategory);
        }
        
        for (GoodsExtend goods : goods_list) {
            
            goods.setCover_image(imageMapper.selectImageBy_id(goods.getCover_id()));
            
            goods.setIndex(goods_list.indexOf(goods) + 1); // 设置index + 1 只有 tag:全部 才设置index
            
            if (StringUtils.isEmpty(goods.getCategory_id()) == false) {
                ShopCategoryExtend shopCategory = temp_category_map.get(goods.getCategory_id());
                if (shopCategory != null) {
                    shopCategory.getGoods_list().add(goods);
                }
            }
        }
        
        ArrayList<ShopCategoryExtend> empty = new ArrayList<>(); // must (边遍历边删除 ->error) 空的分类(分类里商品数据为空) ->移除空的分类
        
        for (ShopCategoryExtend shopCategory : shop.getCategory_list()) {
            
            if (shopCategory.getGoods_list() == null || shopCategory.getGoods_list().size() == 0) {
                empty.add(shopCategory); // 去空 (分类下 没有goods)
            }
        }
        
        shop.getCategory_list().removeAll(empty);
        
        if (goods_list.size() > 0) {
            ShopCategoryExtend shopCategory = new ShopCategoryExtend();
            shopCategory.setName("全部商品");
            shopCategory.setGoods_list(goods_list);
            shop.getCategory_list().add(0, shopCategory);
        }
        
        return ResponseData.success(shop);
    }
    
    @RequestMapping(value = "shop_goods")
    public ResponseData shop_goods(String shop_id) {
        
        List<GoodsExtend> goods_list = goodsMapper.selectByShop_id(shop_id);
        
        return ResponseData.success(goods_list);
    }
    
    @RequestMapping(value = "update_shop_info", method = RequestMethod.GET)
    public ResponseData update_shop_info(Shop shop) { //@RequestBody
        
        if (StringUtils.isEmpty(shop.getUser_id())) {
            return ResponseData.error("参数错误");
        }
    
        if (shop.getNum_code() != null) {
            if (shop.getNum_code().length() > 4 || shop.getNum_code().length() <= 3) {
                return ResponseData.error("搜索码错误");
                
            }else if (Integer.parseInt(shop.getNum_code()) <= 999) {
                return ResponseData.error("搜索码错误");
                
            } else if (Integer.parseInt(shop.getNum_code()) >= 2000){
                return ResponseData.error("搜索码错误");
            }
        }
        
        shopMapper.updateSelectiveBy_id(shop);
        
        return ResponseData.success("修改成功");
    }
    
    @RequestMapping(value = "insert_shop_bulletin", method = RequestMethod.POST)
    public ResponseData insert_shop_bulletin(@RequestBody ShopBulletin bulletin) {
        
        if (bulletin == null || StringUtils.isEmpty(bulletin.getShop_id())) {
            return ResponseData.error("参数错误");
        }
        
        String bulletin_id = IdUtil.getSnowflake(1, 1).nextIdStr();
        bulletin.setBulletin_id(bulletin_id);
        
        bulletin.setCreate_timestamp((int) (System.currentTimeMillis() / 1000));
        
        bulletinMapper.insertSelective(bulletin);
        
        return ResponseData.success("操作成功");
    }
    
    @RequestMapping(value = "create_goods", method = RequestMethod.POST)
    public ResponseData create_goods(@RequestBody GoodsExtend goods) {
        
        String goods_id = IdUtil.getSnowflake(1, 1).nextIdStr();
        goods.setGoods_id(goods_id);
        goods.setShop_id(goods.getShop_id());
        
        imageMapper.insertBatch(goods.getBanner_list());
        
        if (StringUtils.isEmpty(goods.getBanner_id())) {
            String banner_id = IdUtil.getSnowflake(1, 1).nextIdStr();
            goods.setBanner_id(banner_id);
        }
        
        if (StringUtils.isEmpty(goods.getDetail_image_id())) {
            String detail_image_id = IdUtil.getSnowflake(1, 1).nextIdStr();
            goods.setDetail_image_id(detail_image_id);
        }
        
        if (goods.getDetail_image_list() != null && goods.getBanner_list().size() > 0) {
            imageMapper.insertBatch(goods.getDetail_image_list());
        }
        
        if (goods.getSku_spec_list() != null && goods.getSku_spec_list().size() > 0) {
            
            for (SkuSpecExtend spec : goods.getSku_spec_list()) {
                spec.setGoods_id(goods_id);
            }
        }
        
        if (goods.getSku_price_list() != null) {
            for (SkuPrice price : goods.getSku_price_list()) {
                price.setSku_price_id(IdUtil.getSnowflake(1, 1).nextIdStr());
                price.setGoods_id(goods_id);
            }
            skuPriceMapper.insertBatch(goods.getSku_price_list());
        }
        
        goodsMapper.insertSelective(goods);
        return ResponseData.success("创建成功");
    }
    
    @RequestMapping("create_shop_category")
    public ResponseData create_shop_category(String shop_id, String name) throws Exception {
        
        ShopCategory shopCategory = new ShopCategory();
        shopCategory.setShop_id(shop_id);
        shopCategory.setName(name);
        
        if (StringUtils.isEmpty(shopCategory.getCategory_id())) {
            shopCategory.setCategory_id(IdUtil.getSnowflake(1, 1).nextIdStr());
        }
        
        shopCategoryMapper.insertSelective(shopCategory);
        return ResponseData.success("创建成功", shopCategory);
    }
    
    @RequestMapping("category_list")
    public ResponseData category_list(String shop_id, String user_id) {
        
        if (shop_id == null || shop_id.length() == 0) {
            Shop shop = shopMapper.selectShopBy_id(shop_id);
            shop_id = shop.getShop_id();
        }
        List<ShopCategoryExtend> category_list = shopCategoryMapper.selectByShop_id(shop_id);
        
        List<GoodsExtend> all_goods_list = goodsMapper.selectByShop_id(shop_id);
        
        ShopCategoryExtend all_goods = new ShopCategoryExtend();
        all_goods.setName("全部");
        all_goods.setGoods_list(all_goods_list);
        category_list.add(0, all_goods);
        
        for (GoodsExtend goods : all_goods_list) {
            goods.setCover_image(imageMapper.selectImageBy_id(goods.getCover_id()));
        }
        
        Map<String, Object> data = new HashMap<>();
        data.put("all_goods_list", all_goods_list);
        data.put("category_list", category_list);
        
        return ResponseData.success(data);
    }
    
    @RequestMapping("update_goods_category")
    public ResponseData update_goods_category(String category_id, @RequestParam("goods_ids") List<String> goods_ids) {
        
        goodsMapper.update_goods_category_id(category_id, goods_ids);
        return ResponseData.success("添加成功");
    }
    
    @PostMapping("follow_shop")
    public ResponseData follow_shop(String user_id, @RequestBody Shop shop) {
        
        Integer exists_id = followingMapper.isFollowingHim(shop.getUser_id(), shop.getShop_id());
        
        if (exists_id != null) {
            
            followingMapper.deleteByPrimaryKey(exists_id);
            
            Map<String, Object> result = new HashMap<>();
            result.put("following_status", false);
            return ResponseData.success("已取消关注", result);
            
        } else {
            UserFollowing record = new UserFollowing();
            record.setUser_id(shop.getUser_id());
            record.setFollowing_id(shop.getShop_id());

//			record.setGender(2); // 2: shop
            
            followingMapper.insertSelective(record);
            
            Map<String, Object> result = new HashMap<>();
            result.put("following_status", true);
            
            return ResponseData.success("已关注", result);
        }
    }
    
    @RequestMapping("sticker_array")
    public ResponseData sticker_array() { // 置顶 标签
        
        // 置顶 - 推荐 - 招牌 - 特色 - 打折 - 优惠 - 精选 - 特价 - 超值 ...
        
        List<String> array = new ArrayList<>();
        array.add("置顶");
        array.add("推荐");
        array.add("招牌");
        array.add("特色");
        array.add("打折");
        array.add("优惠");
        array.add("精选");
        array.add("特价");
        array.add("超值");
        
        return ResponseData.success(array);
    }
    
    @RequestMapping("shop_manage_list")
    public ResponseData shop_manage_list() {
        
        String url = "https://img1.baidu.com/it/u=3384796346,381674655&fm=253&fmt=auto&app=138&f=JPEG?w=889&h=500";
        List<Object> section_list = new ArrayList<>();
        
        //-----
        List<ShopManageTool> section_1_list = new ArrayList<>();
        
        HashMap<Object, Object> manage = new HashMap<>();
        manage.put("title", "店铺管理");
        manage.put("section_item_list", section_1_list);
        section_list.add(manage);
        
        section_1_list.add(new ShopManageTool("店铺信息", "店铺相关信息", url));
        section_1_list.add(new ShopManageTool("商品列表", "店铺相关信息", url));
        section_1_list.add(new ShopManageTool("分类管理", "店铺相关信息", url));
        section_1_list.add(new ShopManageTool("店铺公告", "店铺相关信息", url));
        //--- end section_1 ---
        
        //--- section_2 ---
        List<ShopManageTool> section_2_list = new ArrayList<>();
        
        HashMap<Object, Object> marketing = new HashMap<>();
        marketing.put("title", "营销工具");
        marketing.put("section_item_list", section_2_list);
        section_list.add(marketing);
        
        section_2_list.add(new ShopManageTool("标签", "设置店铺的 标签", url));
        section_2_list.add(new ShopManageTool("关键字", "设置店铺搜索 关键字", url));
        section_2_list.add(new ShopManageTool("搜索码", "设置店铺的 搜索数字", url));
        section_2_list.add(new ShopManageTool("满减券", "给商品设置 满减券", url));
        section_2_list.add(new ShopManageTool("优惠券", "给商品设置 优惠券", url));
        section_2_list.add(new ShopManageTool("折扣券", "给商品设置 折扣券", url));
        //-- end section_2 ---
        
        return ResponseData.success(section_list);
    }
    
    @RequestMapping("city_list")
    public ResponseData city_list() {
        ArrayList<Object> provinces = new ArrayList<>();
        
        Province jss = new Province("江苏省");
        
        City czs = new City("常州市");
        czs.getArea_list().add(new Area("新北区"));
        czs.getArea_list().add(new Area("天宁区"));
        czs.getArea_list().add(new Area("钟楼区"));
        czs.getArea_list().add(new Area("武进区"));
        czs.getArea_list().add(new Area("金坛区"));
        
        jss.getCity_list().add(czs);
        
        //----- 宿迁市 -----
        City sqs = new City("宿迁市");
        sqs.getArea_list().add(new Area("泗阳县"));
        sqs.getArea_list().add(new Area("沭阳县"));
        sqs.getArea_list().add(new Area("泗洪县"));
        jss.getCity_list().add(sqs);
        provinces.add(jss);

//        //--- 浙江省 ---
//        Province zjs = new Province("浙江省");
//        provinces.add(zjs);
//        // --- 杭州市 ---
//        City hzs = new City("杭州市");
//        hzs.getArea_list().add(new Area("上城区"));
//        hzs.getArea_list().add(new Area("下城区"));
//        hzs.getArea_list().add(new Area("江干区"));
//        hzs.getArea_list().add(new Area("拱墅区"));
//        hzs.getArea_list().add(new Area("西湖区"));
//        hzs.getArea_list().add(new Area("滨江区"));
//        hzs.getArea_list().add(new Area("萧山区"));
//        hzs.getArea_list().add(new Area("余杭区"));
//        hzs.getArea_list().add(new Area("富阳区"));
//        hzs.getArea_list().add(new Area("临安区"));
//
//        zjs.getCity_list().add(hzs);
        
        return ResponseData.success(provinces);
    }
    
    class Province {
        String name;
        
        List<City> city_list = new ArrayList<>();
        
        public Province(String name) {
            this.name = name;
        }
        
        public String getName() {
            return name;
        }
        
        public void setName(String name) {
            this.name = name;
        }
        
        public List<City> getCity_list() {
            return city_list;
        }
        
        public void setCity_list(List<City> city_list) {
            this.city_list = city_list;
        }
    }
    
    class City {
        String name;
        List<Area> area_list = new ArrayList<>();
        
        public City(String name) {
            this.name = name;
        }
        
        public String getName() {
            return name;
        }
        
        public void setName(String name) {
            this.name = name;
        }
        
        public List<Area> getArea_list() {
            return area_list;
        }
        
        public void setArea_list(List<Area> area_list) {
            this.area_list = area_list;
        }
    }
    
    class Area {
        String name;
        
        public Area(String name) {
            this.name = name;
        }
        
        public String getName() {
            return name;
        }
        
        public void setName(String name) {
            this.name = name;
        }
    }
    
    class ShopManageTool {
        
        private String title;
        private String subtitle;
        private String icon_url;
        private String title_color;
        private String bg_color;
        
        public ShopManageTool() {
        }
        
        public ShopManageTool(String title, String subtitle, String icon_url) {
            this.title = title;
            this.subtitle = subtitle;
            this.icon_url = icon_url;
        }
        
        public ShopManageTool(String title, String subtitle, String icon_url, String title_color, String bg_color) {
            this.title = title;
            this.subtitle = subtitle;
            this.icon_url = icon_url;
            this.title_color = title_color;
            this.bg_color = bg_color;
        }
        
        public String getTitle() {
            return title;
        }
        
        public void setTitle(String title) {
            this.title = title;
        }
        
        public String getSubtitle() {
            return subtitle;
        }
        
        public void setSubtitle(String subtitle) {
            this.subtitle = subtitle;
        }
        
        public String getIcon_url() {
            return icon_url;
        }
        
        public void setIcon_url(String icon_url) {
            this.icon_url = icon_url;
        }
        
        public String getTitle_color() {
            return title_color;
        }
        
        public void setTitle_color(String title_color) {
            this.title_color = title_color;
        }
        
        public String getBg_color() {
            return bg_color;
        }
        
        public void setBg_color(String bg_color) {
            this.bg_color = bg_color;
        }
    }
}
