package com.chen.mapper;

import com.chen.entity.GoodsCollection;

public interface GoodsCollectionMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(GoodsCollection record);

    int insertSelective(GoodsCollection record);

    GoodsCollection selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(GoodsCollection record);

    int updateByPrimaryKey(GoodsCollection record);
}