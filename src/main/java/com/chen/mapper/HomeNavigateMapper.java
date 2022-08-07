package com.chen.mapper;

import com.chen.entity.HomeNavigate;

public interface HomeNavigateMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(HomeNavigate record);

    int insertSelective(HomeNavigate record);

    HomeNavigate selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(HomeNavigate record);

    int updateByPrimaryKey(HomeNavigate record);
}