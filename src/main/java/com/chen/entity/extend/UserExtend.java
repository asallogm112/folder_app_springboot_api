package com.chen.entity.extend;

import com.chen.entity.Image;
import com.chen.entity.User;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class UserExtend extends User{
    
	int fans_count;
	int moments_count; 
	int following_count;
	
	Image avatar_image;
}