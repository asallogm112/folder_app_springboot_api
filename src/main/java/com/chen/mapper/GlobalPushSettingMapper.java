package com.chen.mapper;

import com.chen.entity.GlobalPushSetting;

public interface GlobalPushSettingMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(GlobalPushSetting record);

    int insertSelective(GlobalPushSetting record);

    GlobalPushSetting selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(GlobalPushSetting record);

    int updateByPrimaryKey(GlobalPushSetting record);
}