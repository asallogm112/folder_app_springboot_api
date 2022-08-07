package com.chen.mapper.extend;

import java.util.List;

import com.chen.entity.extend.UserFollowingExtend;
import com.chen.mapper.UserFollowingMapper;

public interface UserFollowingMapperExtend extends UserFollowingMapper {

	List<UserFollowingExtend> selectMyFollowingList(String user_id);

	List<UserFollowingExtend> selectMyFollowersList(String user_id);

	List<UserFollowingExtend> selectFollowingList(String user_id, String following_id);

	List<UserFollowingExtend> selectFollowersList(String user_id, String following_id);
	
	Integer isFollowingHim(String user_id, String following_id);
	
	Integer countMyFollowingList(String user_id);
	
	Integer countMyFollowersList(String user_id);
}
