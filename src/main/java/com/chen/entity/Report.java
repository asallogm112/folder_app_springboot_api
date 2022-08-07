package com.chen.entity;

import java.util.Date;

public class Report {
    private Integer id;

    private String user_id;

    private String report_user_id;

    private String report_comment_id;

    private String report_moment_id;

    private String content;

    private String phone;

    private String image_id;

    private String audio_id;

    private String reply_content;

    private Date create_time;

    private Integer create_timestamp;

    private Date update_time;

    private Integer handled;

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

    public String getReport_user_id() {
        return report_user_id;
    }

    public void setReport_user_id(String report_user_id) {
        this.report_user_id = report_user_id;
    }

    public String getReport_comment_id() {
        return report_comment_id;
    }

    public void setReport_comment_id(String report_comment_id) {
        this.report_comment_id = report_comment_id;
    }

    public String getReport_moment_id() {
        return report_moment_id;
    }

    public void setReport_moment_id(String report_moment_id) {
        this.report_moment_id = report_moment_id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getImage_id() {
        return image_id;
    }

    public void setImage_id(String image_id) {
        this.image_id = image_id;
    }

    public String getAudio_id() {
        return audio_id;
    }

    public void setAudio_id(String audio_id) {
        this.audio_id = audio_id;
    }

    public String getReply_content() {
        return reply_content;
    }

    public void setReply_content(String reply_content) {
        this.reply_content = reply_content;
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

    public Integer getHandled() {
        return handled;
    }

    public void setHandled(Integer handled) {
        this.handled = handled;
    }
}