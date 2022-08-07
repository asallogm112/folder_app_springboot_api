package com.chen.mapper;

import com.chen.entity.ExpressAddress;

public interface ExpressAddressMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(ExpressAddress record);

    int insertSelective(ExpressAddress record);

    ExpressAddress selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(ExpressAddress record);

    int updateByPrimaryKey(ExpressAddress record);
}