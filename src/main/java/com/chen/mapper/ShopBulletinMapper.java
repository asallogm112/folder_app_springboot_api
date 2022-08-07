package com.chen.mapper;

import com.chen.entity.ShopBulletin;

public interface ShopBulletinMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(ShopBulletin record);

    int insertSelective(ShopBulletin record);

    ShopBulletin selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(ShopBulletin record);

    int updateByPrimaryKey(ShopBulletin record);
}