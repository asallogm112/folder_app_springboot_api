package com.chen.entity;

public class GlobalPushSetting {
    private Integer id;

    private String user_id;

    private Integer push_offline_enable;

    private Integer push_like_enable;

    private Integer push_comment_at_enable;

    private Integer push_follow_me_enable;

    private Integer push_following_update_enable;

    private Integer push_live_stream_enable;

    private Integer push_show_preview_enable;

    private Integer push_apns_enable;

    private Integer who_can_chat_me;

    private String receive_msg_begin_time;

    private String receive_msg_end_time;

    private Integer new_msg_banner_enable;

    private Integer new_msg_sound_enable;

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

    public Integer getPush_offline_enable() {
        return push_offline_enable;
    }

    public void setPush_offline_enable(Integer push_offline_enable) {
        this.push_offline_enable = push_offline_enable;
    }

    public Integer getPush_like_enable() {
        return push_like_enable;
    }

    public void setPush_like_enable(Integer push_like_enable) {
        this.push_like_enable = push_like_enable;
    }

    public Integer getPush_comment_at_enable() {
        return push_comment_at_enable;
    }

    public void setPush_comment_at_enable(Integer push_comment_at_enable) {
        this.push_comment_at_enable = push_comment_at_enable;
    }

    public Integer getPush_follow_me_enable() {
        return push_follow_me_enable;
    }

    public void setPush_follow_me_enable(Integer push_follow_me_enable) {
        this.push_follow_me_enable = push_follow_me_enable;
    }

    public Integer getPush_following_update_enable() {
        return push_following_update_enable;
    }

    public void setPush_following_update_enable(Integer push_following_update_enable) {
        this.push_following_update_enable = push_following_update_enable;
    }

    public Integer getPush_live_stream_enable() {
        return push_live_stream_enable;
    }

    public void setPush_live_stream_enable(Integer push_live_stream_enable) {
        this.push_live_stream_enable = push_live_stream_enable;
    }

    public Integer getPush_show_preview_enable() {
        return push_show_preview_enable;
    }

    public void setPush_show_preview_enable(Integer push_show_preview_enable) {
        this.push_show_preview_enable = push_show_preview_enable;
    }

    public Integer getPush_apns_enable() {
        return push_apns_enable;
    }

    public void setPush_apns_enable(Integer push_apns_enable) {
        this.push_apns_enable = push_apns_enable;
    }

    public Integer getWho_can_chat_me() {
        return who_can_chat_me;
    }

    public void setWho_can_chat_me(Integer who_can_chat_me) {
        this.who_can_chat_me = who_can_chat_me;
    }

    public String getReceive_msg_begin_time() {
        return receive_msg_begin_time;
    }

    public void setReceive_msg_begin_time(String receive_msg_begin_time) {
        this.receive_msg_begin_time = receive_msg_begin_time;
    }

    public String getReceive_msg_end_time() {
        return receive_msg_end_time;
    }

    public void setReceive_msg_end_time(String receive_msg_end_time) {
        this.receive_msg_end_time = receive_msg_end_time;
    }

    public Integer getNew_msg_banner_enable() {
        return new_msg_banner_enable;
    }

    public void setNew_msg_banner_enable(Integer new_msg_banner_enable) {
        this.new_msg_banner_enable = new_msg_banner_enable;
    }

    public Integer getNew_msg_sound_enable() {
        return new_msg_sound_enable;
    }

    public void setNew_msg_sound_enable(Integer new_msg_sound_enable) {
        this.new_msg_sound_enable = new_msg_sound_enable;
    }
}