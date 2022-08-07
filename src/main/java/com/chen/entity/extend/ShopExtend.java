package com.chen.entity.extend;

import com.chen.entity.Goods;
import com.chen.entity.Image;
import com.chen.entity.Shop;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
public class ShopExtend extends Shop {
    
    int fans_count;
    int moments_count;
    int following_count;
    boolean me_following;
    
    private List<GoodsExtend> goods_list;
    
    private Image avatar_image;
    private List<String> tag_list;
    
    private List<Image> vr_image_list;
    private List<Image> banner_list;
    private List<Image> video_list;
    private List<Image> scene_list;
    
    private ShopBulletinExtend bulletin;
    private List<ShopCategoryExtend> category_list;
}