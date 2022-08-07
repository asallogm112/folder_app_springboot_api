package com.chen.mapper;

import com.chen.entity.ApplyShop;

public interface ApplyShopMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(ApplyShop record);

    int insertSelective(ApplyShop record);

    ApplyShop selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(ApplyShop record);

    int updateByPrimaryKey(ApplyShop record);
}