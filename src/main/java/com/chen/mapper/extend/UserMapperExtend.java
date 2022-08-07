package com.chen.mapper.extend;

import com.chen.entity.User;
import com.chen.entity.extend.UserExtend;
import com.chen.mapper.UserMapper;

public interface UserMapperExtend extends UserMapper{ 
    
	UserExtend selectByUser_Id(String user_id);

    UserExtend selectByPhone(String phone);
    
    void updateSelectiveBy_id(User user);
}