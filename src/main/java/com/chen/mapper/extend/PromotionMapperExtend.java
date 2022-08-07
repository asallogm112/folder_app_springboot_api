package com.chen.mapper.extend;

import java.util.List;

import com.chen.entity.GoodsPromotion;
 
public interface PromotionMapperExtend{ 
    
    List<GoodsPromotion> selectByGoods_id(String goods_id);
}