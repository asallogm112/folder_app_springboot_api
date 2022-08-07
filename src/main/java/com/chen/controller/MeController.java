package com.chen.controller;

import com.chen.bo.BaseParams;
import com.chen.bo.ResponseData;
import com.chen.entity.Feedback;
import com.chen.entity.GoodsCollection;
import com.chen.entity.Report;
import com.chen.entity.extend.GoodsCollectionExtend;
import com.chen.entity.extend.GoodsExtend;
import com.chen.entity.extend.ShopExtend;
import com.chen.entity.extend.UserExtend;
import com.chen.mapper.FeedbackMapper;
import com.chen.mapper.ReportMapper;
import com.chen.mapper.extend.*;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.chen.bo.ResponseData.Session_Invalid;

@RestController
@RequestMapping("me")
public class MeController {
    
    @Autowired
    UserMapperExtend userMapper;
    
    @Autowired
    MomentMapperExtend momentMapper;
    
    @Autowired
    UserFollowingMapperExtend followingMapper;
    
    @Autowired
    ShopMapperExtend shopMapper;
    
    @Autowired
    GoodsCollectionMapperExtend collectionMapper;
    
    @Autowired
    GoodsMapperExtend goodsMapper;
    
    @Autowired
    FeedbackMapper feedbackMapper;
    
    @Autowired
    ReportMapper reportMapper;
    
    @Autowired
    ImageMapperExtend imageMapper;
    
    @RequestMapping("user_center")
    public ResponseData user_center(String user_id, BaseParams base_params) throws Exception {
        
        // json_data to return
        Map<String, Object> json_data = new HashMap<>();
        
        // section_list
        List<Object> section_list = new ArrayList<>();
        json_data.put("section_list", section_list);
        
        UserExtend user = userMapper.selectByUser_Id(user_id);
        
        if (user == null){
            return ResponseData.error(Session_Invalid,"会话无效,请重新登录");
        }
        user.setAvatar_image(imageMapper.selectImageBy_id(user.getAvatar_id()));
        
        // 3个 count
        user.setMoments_count(momentMapper.selectCountById(user_id));
        user.setFans_count(followingMapper.countMyFollowersList(user_id));
        user.setFollowing_count(followingMapper.countMyFollowingList(user_id));
        
        // section_0
        section_list.add(user);

		ShopExtend shop = shopMapper.selectShopBy_id(user_id);

//		if (shop == null) {
//
//		} else {
//			shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));
//
//			shop.setMoments_count(momentMapper.selectCountById(user_id));
//			shop.setFans_count(followingMapper.countMyFollowersList(user_id));
//			shop.setFollowing_count(followingMapper.countMyFollowingList(user_id));
//
//			// section_0
//			section_list.add(shop);
//		}
        
        // section_1
        List<Object> section_1 = new ArrayList<>();
        section_list.add(section_1);
        
        // section_2
        List<Object> section_2 = new ArrayList<>();
        section_list.add(section_2);
        
        // 我的店铺 购物车 我的订单
        // 商品收藏 , 商品关注 , 关注的店铺 , 关注的人
        
        if (shop != null) { // 商家
            // section 1
            Map<String, Object> shop_map = new HashMap<String, Object>();
            section_1.add(shop_map);
            if (shop.getStatus() <= 0) {
                shop_map.put("title", "创建店铺");
                shop_map.put("image", "msg_icon_horn");
            } else {
                shop_map.put("title", "我的店铺");
                shop_map.put("image", "msg_icon_mail");
            }
            
            Map<String, Object> user_order_map = new HashMap<String, Object>();
            section_1.add(user_order_map);
            user_order_map.put("title", "用户订单");
            user_order_map.put("image", "me_img_txt_photo");
            
            Map<String, Object> income = new HashMap<String, Object>();
            income.put("title", "我的收入");
            income.put("image", "msg_icon_praise");
            section_1.add(income);
            
            // section 2
            Map<String, Object> album = new HashMap<String, Object>();
            album.put("title", "我的订单");
            album.put("image", "me_img_txt_photo");
            section_2.add(album);
            
            Map<String, Object> cart = new HashMap<String, Object>();
            cart.put("title", "购物车");
            cart.put("image", "live_shopping_cart");
            section_2.add(cart);
            
        } else { // 个人
            
            // section 1
            Map<String, Object> album = new HashMap<String, Object>();
            album.put("title", "我的订单");
            album.put("image", "me_img_txt_photo");
            section_1.add(album);
            
            Map<String, Object> cart = new HashMap<String, Object>();
            cart.put("title", "购物车");
            cart.put("image", "me_img_txt_kefu");
            section_1.add(cart);
        }
        
        // section 2
        Map<String, Object> like = new HashMap<String, Object>();
        like.put("title", "喜欢和赞");
        like.put("image", "me_img_txt_like");
        section_2.add(like);
        
        // to talk about
//		Map<String, Object> history = new HashMap<String, Object>();
//		history.put("title", "浏览历史");
//		history.put("image", "me_img_txt_history");
//		section_2.add(history);
        
        Map<String, Object> kefu = new HashMap<String, Object>();
        section_2.add(kefu);
        kefu.put("title", "官方客服");
        kefu.put("image", "me_img_txt_kefu");
        
        // action_info
        Map<String, Object> chat_info = new HashMap<>();
        
        chat_info.put("receiver_id", "10086");
        chat_info.put("receiver_name", "官方客服");
        chat_info.put("receiver_avatar",
                "https://folder-app.oss-cn-shanghai.aliyuncs.com/web/ff707f801f2199cc9a51db16f1096bb6/1612576902_1612803383.jpg/small");
        kefu.put("chat_info", chat_info);
        
        // 地址管理
        Map<String, Object> address = new HashMap<String, Object>();
        section_2.add(address);
        address.put("title", "地址管理");
        address.put("image", "me_img_txt_history");
        
        Map<String, Object> collect_goods = new HashMap<String, Object>();
        section_2.add(collect_goods);
        collect_goods.put("title", "商品收藏");
        collect_goods.put("image", "me_img_txt_feedback");
        
//        夜间模式
//        int index = base_params.getOs_version().indexOf(".", 0);
//        String version = base_params.getOs_version().substring(0, index);
//
//        if (version != null && Integer.parseInt(version) >= 13) { // iOS >= 13
//            Map<String, Object> mode = new HashMap<String, Object>();
//            section_2.add(mode);
//            mode.put("title", "夜间模式");
//            mode.put("image", "me_img_txt_feedback");
//        }
        
        Map<String, Object> feedback = new HashMap<String, Object>();
        section_2.add(feedback);
        feedback.put("title", "意见反馈");
        feedback.put("image", "me_img_txt_photo");
        
        return ResponseData.success(json_data);
    }
    
    @RequestMapping("collection_list")
    public ResponseData collection_list(String user_id) {
        
        List<GoodsCollectionExtend> list = collectionMapper.selectByUser_id(user_id);
        
        for (GoodsCollectionExtend collection : list) {
            GoodsExtend goods = goodsMapper.selectByGoods_id(collection.getGoods_id());
            
            goods.setCover_image(imageMapper.selectImageBy_id(goods.getCover_id()));
            collection.setGoods(goods);
        }
        return ResponseData.success(list);
    }
    
    @PostMapping("add_collection")
    public ResponseData add_collection(@RequestBody GoodsCollection bo) {
        
        int exists = collectionMapper.existsCollection(bo.getUser_id(), bo.getGoods_id());
        
        if (exists > 0) {
            
            collectionMapper.deleteCollection(bo.getUser_id(), bo.getGoods_id());
            
            return ResponseData.success("取消收藏");
        } else {
            
            GoodsExtend goods = goodsMapper.selectByGoods_id(bo.getGoods_id());
            
            if (goods == null) {
                return ResponseData.error("商品不存在 或 已下架");
            }
            
            BeanUtils.copyProperties(goods, bo);
            
            bo.setAdd_price(goods.getPrice());
            
            bo.setCreate_timestamp((int) (System.currentTimeMillis() / 1000));
            
            collectionMapper.insertSelective(bo);
            
            return ResponseData.success("收藏成功");
        }
    }
    
    @PostMapping("report")
    public ResponseData feedback(@RequestBody Report record) {
        
        record.setCreate_timestamp((int) (System.currentTimeMillis() / 1000));
        
        reportMapper.insertSelective(record);
        return ResponseData.success("提交成功");
    }
    
    @PostMapping("feedback")
    public ResponseData report(@RequestBody Feedback record) {
        
        record.setCreate_timestamp((int) (System.currentTimeMillis() / 1000));
        
        feedbackMapper.insertSelective(record);
        return ResponseData.success("提交成功");
    }
}
