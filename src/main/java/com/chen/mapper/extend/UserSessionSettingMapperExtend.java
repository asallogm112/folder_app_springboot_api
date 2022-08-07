package com.chen.mapper.extend;

import com.chen.entity.UserSessionSetting;
import com.chen.mapper.UserSessionSettingMapper;

public interface UserSessionSettingMapperExtend extends UserSessionSettingMapper{

	UserSessionSetting selectById(String user_id,String other_id);
	
	int updateBySelective(UserSessionSetting record);
}
