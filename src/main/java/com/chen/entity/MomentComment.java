package com.chen.entity;

import java.util.Date;

public class MomentComment {
    private Integer id;

    private String comment_id;

    private String moment_id;

    private String user_id;

    private String comment;

    private Integer me_digged;

    private Integer reply_total;

    private String reply_to_cid;

    private String reply_to_uid;

    private Date create_time;

    private Integer create_timestamp;

    private Date update_time;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getComment_id() {
        return comment_id;
    }

    public void setComment_id(String comment_id) {
        this.comment_id = comment_id;
    }

    public String getMoment_id() {
        return moment_id;
    }

    public void setMoment_id(String moment_id) {
        this.moment_id = moment_id;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Integer getMe_digged() {
        return me_digged;
    }

    public void setMe_digged(Integer me_digged) {
        this.me_digged = me_digged;
    }

    public Integer getReply_total() {
        return reply_total;
    }

    public void setReply_total(Integer reply_total) {
        this.reply_total = reply_total;
    }

    public String getReply_to_cid() {
        return reply_to_cid;
    }

    public void setReply_to_cid(String reply_to_cid) {
        this.reply_to_cid = reply_to_cid;
    }

    public String getReply_to_uid() {
        return reply_to_uid;
    }

    public void setReply_to_uid(String reply_to_uid) {
        this.reply_to_uid = reply_to_uid;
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

    public Date getUpdate_time() {
        return update_time;
    }

    public void setUpdate_time(Date update_time) {
        this.update_time = update_time;
    }
}