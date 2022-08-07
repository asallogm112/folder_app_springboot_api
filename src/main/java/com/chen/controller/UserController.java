package com.chen.controller;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.RandomUtil;
import com.chen.bo.BaseParams;
import com.chen.bo.ChatPermission;
import com.chen.bo.ResponseData;
import com.chen.bo.WXLogin;
import com.chen.config.GlobalConfig;
import com.chen.entity.*;
import com.chen.entity.extend.ShopExtend;
import com.chen.entity.extend.UserExtend;
import com.chen.entity.extend.UserFollowingExtend;
import com.chen.mapper.extend.*;
import com.google.gson.Gson;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.configurationprocessor.json.JSONObject;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("user")
public class UserController {
    
    @Autowired
    UserMapperExtend userMapper;
    
    @Autowired
    MomentMapperExtend momentMapper;
    
    @Autowired
    GlobalPushSettingMapperExtend globalPushSettingMapper;
    
    @Autowired
    UserFollowingMapperExtend followingMapper;
    
    @Autowired
    ExpressAddressMapperExtend addressMapper;
    
    @Autowired
    ShopMapperExtend shopMapper;
    
    @Autowired
    ImageMapperExtend imageMapper;
    
    @Autowired
    StringRedisTemplate redisTemplate;
    
    @RequestMapping("wx_login")
    public ResponseData wxLogin(String code) {
        
        OkHttpClient client = new OkHttpClient.Builder().connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(10, TimeUnit.SECONDS).writeTimeout(10, TimeUnit.SECONDS).build();
        
        String appid = "wx3521538652c94aa3";
        String secret = "6c80c4ffd108c662f648f32b0e9e7429";
        Request request = new Request.Builder().get().url("https://api.weixin.qq.com/sns/oauth2/access_token?appid="
                + appid + "&secret=" + secret + "&code=" + code + "&grant_type=authorization_code").build();
        
        User user = null;
        try {
            Response resp = client.newCall(request).execute();
            String jsonStr = resp.body().string();
            JSONObject json = new JSONObject(jsonStr);
            
            String openid = json.getString("openid");
            user = userMapper.selectByUser_Id(openid);
            if (user == null) {
                System.err.println("need 注册...");
                user = new User();
                
                Request request2 = new Request.Builder().get()
                        .url("https://api.weixin.qq.com/sns/userinfo?access_token=" + json.getString("access_token")
                                + "&openid=" + openid)
                        .build();
                Response resp2 = client.newCall(request2).execute();
                String jsonStr2 = resp2.body().string();
                
                String avatar_id = IdUtil.getSnowflake(1, 1).nextIdStr();
                
                String user_id = IdUtil.getSnowflake(1, 1).nextIdStr();
                
                WXLogin wx = new Gson().fromJson(jsonStr2, WXLogin.class);
                user.setUser_id(user_id);
                user.setOpen_id(wx.getOpenid());
//				user.setAvatar_url_large(wx.getHeadimgurl());
//				user.setAvatar_url_small(wx.getHeadimgurl());
                user.setAvatar_id(avatar_id);
                user.setCity(wx.getCity());
                user.setNickname(wx.getNickname());
                user.setGender(wx.getSex());
                
                userMapper.insertSelective(user);
                
                Image avatar_image = new Image();
                avatar_image.setUser_id(user_id);
                avatar_image.setImage_id(avatar_id);
                avatar_image.setImage_uri(wx.getHeadimgurl());
                avatar_image.setUrl_prefix_host(""); // 因为已经包含了 full path
                avatar_image.setUrl_suffix_small("");
                avatar_image.setUrl_suffix_large("");
                avatar_image.setCreate_timestamp((int) (System.currentTimeMillis() / 1000));
                
                imageMapper.insertSelective(avatar_image);
                
            } else {
                System.err.println("登录成功");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseData.error("未知错误(1010)");
        }
        return ResponseData.success("登录成功", user);
    }
    
    @RequestMapping("user_info")
    public ResponseData user_info(String id) {
        
        return ResponseData.success(userMapper.selectByUser_Id(id));
    }
    
    // TODO: 2022/7/13  send_code
    @RequestMapping("send_code")
    public ResponseData send_code(BaseParams baseParams, String phone) {
    
        // TODO: 2022/7/13  鉴权
        //sms_code = redisTemplate.opsForValue().get(phone);
    
        return ResponseData.success("验证码发送成功");
    }
    @RequestMapping("sms_login")
    public ResponseData sms_login(String phone, String code) {
        
        if (StringUtils.isEmpty(phone) || StringUtils.isEmpty(code)) {
            return ResponseData.error("验证码或者手机号错误");
        }
        
        String sms_code = "5607";
//        try {
//            sms_code = redisTemplate.opsForValue().get(phone);
//        } catch (Exception e) {
//            sms_code = "5607";
//        }
        
        if (sms_code != null && sms_code.equals(code)) {
            
            User user = userMapper.selectByPhone(phone);
            if (user == null) {
                user = new User();
                String user_id = GlobalConfig.getSlowFlake().nextIdStr();
                user.setUser_id(user_id);
                user.setPhone(phone);
        
                user.setNickname("用户" + RandomUtil.randomString(4) + phone.substring(9));
                int result = userMapper.insertSelective(user);
                if (result <= 0) {
                    return ResponseData.error("注册失败,请稍后重试");
                }
            }
            return ResponseData.success("登录成功", user);
        } else {
            return ResponseData.error("验证码或者手机号错误");
        }
    }
    
    @RequestMapping("global_push_setting_section_list")
    public ResponseData global_push_setting_section_list(String user_id) {
        
        GlobalPushSetting global_push_setting = globalPushSettingMapper.selectById(user_id);
        
        if (global_push_setting == null) {
            global_push_setting = new GlobalPushSetting();
            
            global_push_setting.setUser_id(user_id);
            int id = globalPushSettingMapper.insertSelective(global_push_setting);
            global_push_setting = globalPushSettingMapper.selectByPrimaryKey(id);
        }
        
        List<Object> global_push_setting_section_list = new ArrayList<>();
        // section_0
        List<Object> section_0 = new ArrayList<>();
        global_push_setting_section_list.add(section_0);
        
        Map<String, Object> section_0_setting_1 = new HashMap<>();
        section_0.add(section_0_setting_1);
        section_0_setting_1.put("key", "接收新消息通知");
        section_0_setting_1.put("value", global_push_setting.getPush_apns_enable());
        section_0_setting_1.put("field", "push_apns_enable");
        
        Map<String, Object> section_0_setting_2 = new HashMap<>();
        section_0.add(section_0_setting_2);
        section_0_setting_2.put("key", "新消息横幅通知");
        section_0_setting_2.put("value", global_push_setting.getNew_msg_banner_enable());
        section_0_setting_2.put("field", "new_msg_banner_enable");
        
        Map<String, Object> section_0_setting_3 = new HashMap<>();
        section_0.add(section_0_setting_3);
        section_0_setting_3.put("key", "新消息声音提示");
        section_0_setting_3.put("value", global_push_setting.getNew_msg_sound_enable());
        section_0_setting_3.put("field", "new_msg_sound_enable");
        
        // section_1
        List<Object> section_1 = new ArrayList<>();
        global_push_setting_section_list.add(section_1);
        
        Map<String, Object> section_1_setting_2 = new HashMap<>();
        section_1.add(section_1_setting_2);
        section_1_setting_2.put("key", "谁可以给我发消息");
        section_1_setting_2.put("value", ChatPermission.whoOf(global_push_setting.getWho_can_chat_me()));
        
        String time;
        if ("00:00".equals(global_push_setting.getReceive_msg_begin_time())
                && "24:00".equals(global_push_setting.getReceive_msg_end_time())) {
            time = "全天";
        } else {
            time = global_push_setting.getReceive_msg_begin_time() + " - " + global_push_setting.getReceive_msg_end_time();
        }
        
        Map<String, Object> section_1_setting_3 = new HashMap<>();
        section_1.add(section_1_setting_3);
        section_1_setting_3.put("key", "接收消息时间段");
        section_1_setting_3.put("value", time);
        
        // section_2
        List<Object> section_2 = new ArrayList<>();
        global_push_setting_section_list.add(section_2);
        
        Map<String, Object> section_2_setting_1 = new HashMap<>();
        section_2.add(section_2_setting_1);
        section_2_setting_1.put("key", "粉丝");
        section_2_setting_1.put("value", global_push_setting.getPush_follow_me_enable());
        section_2_setting_1.put("field", "push_follow_me_enable");
        
        // section_2_setting_2
        Map<String, Object> section_2_setting_2 = new HashMap<>();
        section_2.add(section_2_setting_2);
        section_2_setting_2.put("key", "评论和回复");
        section_2_setting_2.put("value", global_push_setting.getPush_comment_at_enable());
        section_2_setting_2.put("field", "push_comment_at_enable");
        
        // section_2_setting_3
        Map<String, Object> section_2_setting_3 = new HashMap<>();
        section_2.add(section_2_setting_3);
        section_2_setting_3.put("key", "喜欢和赞");
        section_2_setting_3.put("value", global_push_setting.getPush_like_enable());
        section_2_setting_3.put("field", "push_like_enable");
        
        // section_2_setting_4
        Map<String, Object> section_2_setting_4 = new HashMap<>();
        section_2.add(section_2_setting_4);
        section_2_setting_4.put("key", "关注的人动态");
        section_2_setting_4.put("value", global_push_setting.getPush_following_update_enable());
        section_2_setting_4.put("field", "push_following_update_enable");
        
        // section_3
        List<Object> section_3 = new ArrayList<>();
        global_push_setting_section_list.add(section_3);
        
        Map<String, Object> section_3_setting_1 = new HashMap<>();
        section_3.add(section_3_setting_1);
        section_3_setting_1.put("key", "清空全部聊天");
        section_3_setting_1.put("value", "");
        
        Map<String, Object> ressult = new HashMap<>();
        ressult.put("global_push_setting_section_list", global_push_setting_section_list);
        ressult.put("global_push_setting", global_push_setting);
        return ResponseData.success(ressult);
    }
    
    @RequestMapping("following_list")
    public ResponseData user_following_list(String user_id, String following_id) {
        
        if (user_id == null || following_id == null) {
            return ResponseData.error("参数错误");
        }
        
        List<UserFollowingExtend> list = null;
        if (user_id.equals(following_id)) {
            list = followingMapper.selectMyFollowingList(user_id);
            
            for (UserFollowingExtend follow : list) {
                ShopExtend shop = shopMapper.selectShopBy_id(follow.getFollowing_id());
                
                if (shop == null) {
                    UserExtend user = userMapper.selectByUser_Id(follow.getFollowing_id());
                    
                    user.setAvatar_image(imageMapper.selectImageBy_id(user.getAvatar_id()));
                    
                    follow.setUser(user);
                } else {
                    shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));
                    
                    follow.setShop(shop);
                }
            }
        } else {
            list = followingMapper.selectFollowingList(user_id, following_id);
            
            for (UserFollowingExtend follow : list) {
                ShopExtend shop = shopMapper.selectShopBy_id(follow.getFollowing_id());
                
                if (shop == null) {
                    UserExtend user = userMapper.selectByUser_Id(follow.getFollowing_id());
                    
                    user.setAvatar_image(imageMapper.selectImageBy_id(user.getAvatar_id()));
                    
                    follow.setUser(user);
                } else {
                    shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));
                    
                    follow.setShop(shop);
                }
            }
        }
        
        return ResponseData.success(list);
        
    }
    
    @RequestMapping("followers_list")
    public ResponseData user_followers_list(String user_id, String following_id) {
        
        if (user_id == null || following_id == null) {
            return ResponseData.error("参数错误");
        }
        
        List<UserFollowingExtend> list = null;
        if (user_id.equals(following_id)) {
            list = followingMapper.selectMyFollowersList(user_id);
            
            for (UserFollowingExtend follow : list) {
                ShopExtend shop = shopMapper.selectShopBy_id(follow.getFollowing_id());
                
                if (shop == null) {
                    UserExtend user = userMapper.selectByUser_Id(follow.getFollowing_id());
                    
                    user.setAvatar_image(imageMapper.selectImageBy_id(user.getAvatar_id()));
                    
                    follow.setUser(user);
                } else {
                    shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));
                    
                    follow.setShop(shop);
                }
            }
            
        } else {
            list = followingMapper.selectFollowersList(user_id, following_id);
            
            for (UserFollowingExtend follow : list) {
                ShopExtend shop = shopMapper.selectShopBy_id(follow.getFollowing_id());
                
                if (shop == null) {
                    UserExtend user = userMapper.selectByUser_Id(follow.getFollowing_id());
                    
                    user.setAvatar_image(imageMapper.selectImageBy_id(user.getAvatar_id()));
                    
                    follow.setUser(user);
                } else {
                    shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));
                    
                    follow.setShop(shop);
                }
            }
        }
        
        return ResponseData.success(list);
    }
    
    @PostMapping("follow_or_unfollow")
    public ResponseData follow_or_unfollow(@RequestBody UserFollowing record) {
        
        if (record == null || record.getUser_id() == null || record.getFollowing_id() == null) {
            return ResponseData.error("参数错误");
        }
        
        Integer exsits_id = followingMapper.isFollowingHim(record.getUser_id(), record.getFollowing_id());
        
        if (exsits_id != null && exsits_id > 0) { // 已关注 ->取消关注
            
            followingMapper.deleteByPrimaryKey(exsits_id);
            return ResponseData.success(0);
            
        } else { // 未关注 ->关注
            
            followingMapper.insertSelective(record);
            
            Integer eachother = followingMapper.isFollowingHim(record.getFollowing_id(), record.getUser_id());
            
            if (eachother != null && eachother > 0) {
                return ResponseData.success(2); // 互相关注
            } else {
                return ResponseData.success(1); // 单向关注
            }
        }
    }
    
    @RequestMapping("express_address_list")
    public ResponseData user_express_address_list(String user_id) {
        
        List<ExpressAddress> data = addressMapper.selectById(user_id);
        
        return ResponseData.success(data);
    }
    
    @RequestMapping("express_address_item")
    public ResponseData user_express_address_item(String user_id, String address_id) {
        
        ExpressAddress data = addressMapper.selectByAddressId(user_id, address_id);
        
        return ResponseData.success(data);
    }
    
    @PostMapping("create_or_update_address")
    public ResponseData create_or_update_address(@RequestBody ExpressAddress address) {
        
        if (address == null || address.getUser_id() == null) {
            return ResponseData.error("参数不合法");
        }
        
        int result = -1;
        
        if (address.getAddress_id() == null) {
            address.setAddress_id(IdUtil.getSnowflake(1, 1).nextIdStr());
            result = addressMapper.insertSelective(address);
        } else {
            result = addressMapper.updateById(address);
        }
        
        if (result <= 0) {
            return ResponseData.error("操作失败");
        }
        
        return ResponseData.success("操作成功", result);
    }
    
    // 我的喜欢列表
    @RequestMapping("my_like_list")
    public ResponseData my_like_list(String user_id) {
        
        ExpressAddress data = null;
        
        return ResponseData.success(data);
    }
}
