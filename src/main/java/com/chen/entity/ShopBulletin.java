package com.chen.entity;

import java.util.Date;

public class ShopBulletin {
    private Integer id;

    private String bulletin_id;

    private String shop_id;

    private String led_text;

    private String led_text_color;

    private String led_direction;

    private String cover_id;

    private String image_id;

    private String video_id;

    private String h5_url;

    private String content;

    private Date create_time;

    private Integer create_timestamp;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getBulletin_id() {
        return bulletin_id;
    }

    public void setBulletin_id(String bulletin_id) {
        this.bulletin_id = bulletin_id;
    }

    public String getShop_id() {
        return shop_id;
    }

    public void setShop_id(String shop_id) {
        this.shop_id = shop_id;
    }

    public String getLed_text() {
        return led_text;
    }

    public void setLed_text(String led_text) {
        this.led_text = led_text;
    }

    public String getLed_text_color() {
        return led_text_color;
    }

    public void setLed_text_color(String led_text_color) {
        this.led_text_color = led_text_color;
    }

    public String getLed_direction() {
        return led_direction;
    }

    public void setLed_direction(String led_direction) {
        this.led_direction = led_direction;
    }

    public String getCover_id() {
        return cover_id;
    }

    public void setCover_id(String cover_id) {
        this.cover_id = cover_id;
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

    public String getH5_url() {
        return h5_url;
    }

    public void setH5_url(String h5_url) {
        this.h5_url = h5_url;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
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