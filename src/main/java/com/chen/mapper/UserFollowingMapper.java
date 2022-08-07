package com.chen.mapper;

import com.chen.entity.UserFollowing;

public interface UserFollowingMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(UserFollowing record);

    int insertSelective(UserFollowing record);

    UserFollowing selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(UserFollowing record);

    int updateByPrimaryKey(UserFollowing record);
}