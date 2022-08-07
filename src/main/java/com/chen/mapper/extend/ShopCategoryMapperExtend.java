package com.chen.mapper.extend;

import java.util.List;

import com.chen.entity.extend.ShopCategoryExtend;
import com.chen.mapper.ShopCategoryMapper;

public interface ShopCategoryMapperExtend extends ShopCategoryMapper{ 
    
    List<ShopCategoryExtend> selectByShop_id(String shop_id);
}