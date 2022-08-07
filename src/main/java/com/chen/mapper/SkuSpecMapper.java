package com.chen.mapper;

import com.chen.entity.SkuSpec;

public interface SkuSpecMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(SkuSpec record);

    int insertSelective(SkuSpec record);

    SkuSpec selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(SkuSpec record);

    int updateByPrimaryKey(SkuSpec record);
}