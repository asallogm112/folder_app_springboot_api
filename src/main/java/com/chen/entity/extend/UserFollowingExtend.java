package com.chen.entity.extend;

import com.chen.entity.UserFollowing;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class UserFollowingExtend extends UserFollowing{

	UserExtend user;
	ShopExtend shop;
}
