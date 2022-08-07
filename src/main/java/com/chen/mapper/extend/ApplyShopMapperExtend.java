package com.chen.mapper.extend;

import com.chen.entity.ApplyShop;
import com.chen.mapper.ApplyShopMapper;

public interface ApplyShopMapperExtend extends ApplyShopMapper {
    
    ApplyShop selectById(String phone);
}
