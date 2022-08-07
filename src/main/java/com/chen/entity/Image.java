package com.chen.entity;

import java.util.Date;

public class Image {
    private Integer id;

    private String image_id;

    private String user_id;

    private String image_title;

    private String image_uri;

    private String image_url_small;

    private String image_url_large;

    private String video_uri;

    private String video_url_hd;

    private String video_url_fhd;

    private Integer image_width;

    private Integer image_height;

    private Integer is_vr;

    private Date create_time;

    private Integer create_timestamp;

    private String url_prefix_host;

    private String url_suffix_small;

    private String url_suffix_large;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getImage_id() {
        return image_id;
    }

    public void setImage_id(String image_id) {
        this.image_id = image_id;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getImage_title() {
        return image_title;
    }

    public void setImage_title(String image_title) {
        this.image_title = image_title;
    }

    public String getImage_uri() {
        return image_uri;
    }

    public void setImage_uri(String image_uri) {
        this.image_uri = image_uri;
    }

    public String getImage_url_small() {
        return image_url_small;
    }

    public void setImage_url_small(String image_url_small) {
        this.image_url_small = image_url_small;
    }

    public String getImage_url_large() {
        return image_url_large;
    }

    public void setImage_url_large(String image_url_large) {
        this.image_url_large = image_url_large;
    }

    public String getVideo_uri() {
        return video_uri;
    }

    public void setVideo_uri(String video_uri) {
        this.video_uri = video_uri;
    }

    public String getVideo_url_hd() {
        return video_url_hd;
    }

    public void setVideo_url_hd(String video_url_hd) {
        this.video_url_hd = video_url_hd;
    }

    public String getVideo_url_fhd() {
        return video_url_fhd;
    }

    public void setVideo_url_fhd(String video_url_fhd) {
        this.video_url_fhd = video_url_fhd;
    }

    public Integer getImage_width() {
        return image_width;
    }

    public void setImage_width(Integer image_width) {
        this.image_width = image_width;
    }

    public Integer getImage_height() {
        return image_height;
    }

    public void setImage_height(Integer image_height) {
        this.image_height = image_height;
    }

    public Integer getIs_vr() {
        return is_vr;
    }

    public void setIs_vr(Integer is_vr) {
        this.is_vr = is_vr;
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

    public String getUrl_prefix_host() {
        return url_prefix_host;
    }

    public void setUrl_prefix_host(String url_prefix_host) {
        this.url_prefix_host = url_prefix_host;
    }

    public String getUrl_suffix_small() {
        return url_suffix_small;
    }

    public void setUrl_suffix_small(String url_suffix_small) {
        this.url_suffix_small = url_suffix_small;
    }

    public String getUrl_suffix_large() {
        return url_suffix_large;
    }

    public void setUrl_suffix_large(String url_suffix_large) {
        this.url_suffix_large = url_suffix_large;
    }
}