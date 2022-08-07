package com.chen.mapper.extend;

import com.chen.entity.GlobalPushSetting;
import com.chen.mapper.GlobalPushSettingMapper;

public interface GlobalPushSettingMapperExtend extends GlobalPushSettingMapper{

	GlobalPushSetting selectById(String user_id);
	
	int updateSelective(GlobalPushSetting record);
}
