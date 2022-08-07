package com.chen.mapper;

import com.chen.entity.SkuPrice;

public interface SkuPriceMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(SkuPrice record);

    int insertSelective(SkuPrice record);

    SkuPrice selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(SkuPrice record);

    int updateByPrimaryKey(SkuPrice record);
}