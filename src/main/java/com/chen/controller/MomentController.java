package com.chen.controller;

import cn.hutool.core.util.IdUtil;
import com.chen.bo.ResponseData;
import com.chen.entity.Image;
import com.chen.entity.MomentComment;
import com.chen.entity.extend.*;
import com.chen.mapper.extend.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("moment")
public class MomentController {
    
    @Autowired
    MomentMapperExtend momentMapper;
    
    @Autowired
    ShopMapperExtend shopMapper;
    
    @Autowired
    ImageMapperExtend imageMapper;
    
    @Autowired
    MomentCommentMapperExtend momentCommentMapper;
    
    @Autowired
    UserMapperExtend userMapper;
    
    @Autowired
    LivestreamMapperExtend livestreamMapper;
    
    @PostMapping("post_moment")
    public ResponseData post_moment(@RequestBody MomentExtend moment) {
        
        try {
            
            moment.setMoment_id(IdUtil.getSnowflake(1, 1).nextIdStr());
            
            moment.setCreate_timestamp((int) (System.currentTimeMillis() / 1000));

//			moment.setCreate_date(DateUtil.today()); //yyyy-MM-dd
            
            momentMapper.insertSelective(moment);
            
            if (moment.getImage_list() != null) { // 朋友圈 图片
                imageMapper.insertBatch(moment.getImage_list());
            }
            return ResponseData.success("发布成功");
            
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseData.error("发布出错了");
        }
    }
    
    @RequestMapping("recommend_moment_list")
    public ResponseData recommend_moment_list(@RequestParam(defaultValue = "0") int cursor_id) {
        
        List<Object> data = new ArrayList<>();
        
        List<MomentExtend> moment_list = momentMapper.selectRecommend(cursor_id, 20);
        data.addAll(moment_list);
        
        for (MomentExtend moment : moment_list) {
            
            ShopExtend shop = shopMapper.selectShopBy_id(moment.getUser_id());
            
            if (shop == null) {
                UserExtend user = userMapper.selectByUser_Id(moment.getUser_id());
    
                if (user != null) {
                    user.setAvatar_image(imageMapper.selectImageBy_id(user.getAvatar_id()));
                    moment.setUser(user);
                }
            } else {
                shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));
                moment.setShop(shop);
            }
            
            if (StringUtils.isEmpty(moment.getVideo_id()) == false) {
                Image video = imageMapper.selectImageBy_id(moment.getVideo_id());
                moment.setVideo(video);
            }
            else if (StringUtils.isEmpty(moment.getImage_id()) == false) {
                List<Image> image_list = imageMapper.selectImageListBy_id(moment.getImage_id());
                moment.setImage_list(image_list);
            }
            else if (StringUtils.isEmpty(moment.getVr_id()) == false) {
                Image vr = imageMapper.selectImageBy_id(moment.getVr_id());
                moment.setVr_image(vr);
            }
            
            moment.setComments_count(momentCommentMapper.select_comment_counts(moment.getMoment_id()));
        }
    
        List<LivestreamExtend> livestreams = livestreamMapper.selectRecommend();
    
        for (LivestreamExtend item : livestreams) {
            UserExtend user = userMapper.selectByUser_Id(item.getUser_id());
    
            if (user != null) {
                user.setAvatar_image(imageMapper.selectImageBy_id(user.getAvatar_id()));
                item.setUser(user);
            }
        }
        
        data.addAll(0, livestreams); // TODO: 2022/6/21  bug, repeat add
        
        return ResponseData.success(data);
    }
    
    @RequestMapping("user_moment_list")
    public ResponseData user_moment_list(int cursor_id, String uid) { //与全局参数里的user_id 冲突
        
        List<MomentExtend> moment_list = momentMapper.selectListByUser_id(cursor_id, 20, uid);
        
        for (MomentExtend moment : moment_list) {
            
            ShopExtend shop = shopMapper.selectShopBy_id(moment.getUser_id());
            
            if (shop == null) {
                UserExtend user = userMapper.selectByUser_Id(moment.getUser_id());
                user.setAvatar_image(imageMapper.selectImageBy_id(user.getAvatar_id()));
                
                moment.setUser(user);
            } else {
                shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));
                
                moment.setShop(shop);
            }
            
            if (StringUtils.isEmpty(moment.getVideo_id()) == false) {
                moment.setVideo(imageMapper.selectImageBy_id(moment.getVideo_id()));
            } else if (StringUtils.isEmpty(moment.getImage_id()) == false) {
                moment.setImage_list(imageMapper.selectImageListBy_id(moment.getImage_id()));
            } else if (StringUtils.isEmpty(moment.getVr_id()) == false) {
                moment.setVr_image(imageMapper.selectImageBy_id(moment.getVr_id()));
            }
            
            moment.setComments_count(momentCommentMapper.select_comment_counts(moment.getMoment_id()));
        }

//		LinkedHashMap<String, Object> result = new LinkedHashMap<>();
//		for (int i = 0; i < 7; i++) {
//			Calendar instance = Calendar.getInstance();
//			instance.add(Calendar.DAY_OF_MONTH, -i);
//			Date date = instance.getTime();
//			String publish_date = format.format(date);
//			 
//			List<Moment> moments = momentMapper.selectByDate(id, page_size, publish_date);
//			for (Moment moment : moments) {
//				moment.setImages(imageMapper.selectByImage_id(moment.getImage_id()));
//				moment.setComment_count(momentCommentMapper.count_comment(moment.getMoment_id()));
//			} 
//			if (i == 0) {
//				result.put("今天", moments);
//			}else if(i == 1) {
//				result.put("昨天", moments);
//			}else { 
//				result.put(i + "天前", moments);
//			} 
//		}
        
        Map<String, Object> result = new HashMap<>();
        
        result.put("moment_list", moment_list);
        
        if (cursor_id <= 0) { // 第一次 进入 v c, 获取用户 user
            ShopExtend shop = shopMapper.selectShopBy_id(uid);
            if (shop != null) {
                shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));
                result.put("user", shop);
            } else {
                UserExtend user = userMapper.selectByUser_Id(uid);
                user.setAvatar_image(imageMapper.selectImageBy_id(user.getAvatar_id()));
                result.put("user", user);
            }
        }
        return ResponseData.success(result);
    }
    
    @RequestMapping("delete_comment")
    public ResponseData delete_comment(String comment_id, String user_id) {
        
        momentCommentMapper.deleteByCommentId(comment_id);
        
        System.err.println(comment_id);
        System.err.println(user_id + ";");
        
        return ResponseData.success("删除成功");
    }
    
    @RequestMapping("districts")
    public ResponseData districts() {
        
        return ResponseData.success();
    }
    
    @RequestMapping("comment_list")
    public ResponseData comment_list(String moment_id, String reply_to_cid) {
        
        List<MomentCommentExtend> comment_list = momentCommentMapper.select_comment_list(moment_id, reply_to_cid);
        for (MomentCommentExtend comment : comment_list) {
            
            ShopExtend shop = shopMapper.selectShopBy_id(comment.getUser_id());
            
            if (shop == null) {
                UserExtend user = userMapper.selectByUser_Id(comment.getUser_id());
                user.setAvatar_image(imageMapper.selectImageBy_id(user.getAvatar_id()));
                
                comment.setUser(user);
            } else {
                shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));
                
                comment.setShop(shop);
            }
            
            comment.setReply_total(momentCommentMapper.select_reply_counts(moment_id, comment.getComment_id()));
        }
        return ResponseData.success(comment_list);
    }
    
    @RequestMapping("post_comment")
    public ResponseData post_comment(@RequestBody MomentComment body) {
        
        String comment_id = IdUtil.getSnowflake(1, 1).nextIdStr();
        body.setComment_id(comment_id);
        
        momentCommentMapper.insertSelective(body);
        
        MomentCommentExtend comment = momentCommentMapper.selectCommentBy_id(body.getMoment_id(), comment_id);
        if (comment == null) {
            return ResponseData.error("评论失败");
        }
        
        ShopExtend shop = shopMapper.selectShopBy_id(comment.getUser_id());
        
        if (shop == null) {
            UserExtend user = userMapper.selectByUser_Id(comment.getUser_id());
            user.setAvatar_image(imageMapper.selectImageBy_id(user.getAvatar_id()));
            
            comment.setUser(user);
        } else {
            shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));
            
            comment.setShop(shop);
        }
        return ResponseData.success("评论成功", comment);
        
    }
    
}
