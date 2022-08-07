package com.chen.entity;

import java.util.Date;

public class UserFollowing {
    private Integer id;

    private String user_id;

    private String following_id;

    private Integer following_status;

    private Integer fans_count;

    private Integer moments_count;

    private Date create_time;

    private Integer create_timestamp;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getFollowing_id() {
        return following_id;
    }

    public void setFollowing_id(String following_id) {
        this.following_id = following_id;
    }

    public Integer getFollowing_status() {
        return following_status;
    }

    public void setFollowing_status(Integer following_status) {
        this.following_status = following_status;
    }

    public Integer getFans_count() {
        return fans_count;
    }

    public void setFans_count(Integer fans_count) {
        this.fans_count = fans_count;
    }

    public Integer getMoments_count() {
        return moments_count;
    }

    public void setMoments_count(Integer moments_count) {
        this.moments_count = moments_count;
    }

    public Date getCreate_time() {
        return create_time;
    }

    public void setCreate_time(Date create_time) {
        this.create_time = create_time;
    }

    public Integer getCreate_timestamp() {
        return create_timestamp;
    }

    public void setCreate_timestamp(Integer create_timestamp) {
        this.create_timestamp = create_timestamp;
    }
}