package com.chen.mapper;

import java.util.List;

import com.chen.entity.GoodsAttention;

public interface GoodsAttentionMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(GoodsAttention record);

    int insertSelective(GoodsAttention record);

    GoodsAttention selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(GoodsAttention record);

    int updateByPrimaryKey(GoodsAttention record);
    
    List<GoodsAttention> selectByGoods_id(String goods_id);
}