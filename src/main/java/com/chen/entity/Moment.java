package com.chen.entity;

import java.util.Date;

public class Moment {
    private Integer id;

    private String moment_id;

    private String user_id;

    private String image_id;

    private String video_id;

    private String vr_id;

    private String title;

    private String location;

    private Double latitude;

    private Double longitude;

    private Integer sticky_on_top;

    private Date create_time;

    private Integer create_timestamp;

    private Date update_time;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public String getImage_id() {
        return image_id;
    }

    public void setImage_id(String image_id) {
        this.image_id = image_id;
    }

    public String getVideo_id() {
        return video_id;
    }

    public void setVideo_id(String video_id) {
        this.video_id = video_id;
    }

    public String getVr_id() {
        return vr_id;
    }

    public void setVr_id(String vr_id) {
        this.vr_id = vr_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public Integer getSticky_on_top() {
        return sticky_on_top;
    }

    public void setSticky_on_top(Integer sticky_on_top) {
        this.sticky_on_top = sticky_on_top;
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