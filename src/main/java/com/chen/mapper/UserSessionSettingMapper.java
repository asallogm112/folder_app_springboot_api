package com.chen.mapper;

import com.chen.entity.UserSessionSetting;

public interface UserSessionSettingMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(UserSessionSetting record);

    int insertSelective(UserSessionSetting record);

    UserSessionSetting selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(UserSessionSetting record);

    int updateByPrimaryKey(UserSessionSetting record);
}