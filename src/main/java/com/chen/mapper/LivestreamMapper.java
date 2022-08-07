package com.chen.mapper;

import com.chen.entity.Livestream;

public interface LivestreamMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(Livestream record);

    int insertSelective(Livestream record);

    Livestream selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(Livestream record);

    int updateByPrimaryKey(Livestream record);
}