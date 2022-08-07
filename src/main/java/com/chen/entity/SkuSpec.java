package com.chen.entity;

import java.util.Date;

public class SkuSpec {
    private Integer id;

    private String goods_id;

    private String title;

    private Integer is_sku_section;

    private String belong_to;

    private String image_id;

    private Date create_time;

    private Integer create_timestamp;

    private Date update_time;

    private Integer update_timestamp;

    private Integer sort_weight;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getGoods_id() {
        return goods_id;
    }

    public void setGoods_id(String goods_id) {
        this.goods_id = goods_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getIs_sku_section() {
        return is_sku_section;
    }

    public void setIs_sku_section(Integer is_sku_section) {
        this.is_sku_section = is_sku_section;
    }

    public String getBelong_to() {
        return belong_to;
    }

    public void setBelong_to(String belong_to) {
        this.belong_to = belong_to;
    }

    public String getImage_id() {
        return image_id;
    }

    public void setImage_id(String image_id) {
        this.image_id = image_id;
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

    public Integer getUpdate_timestamp() {
        return update_timestamp;
    }

    public void setUpdate_timestamp(Integer update_timestamp) {
        this.update_timestamp = update_timestamp;
    }

    public Integer getSort_weight() {
        return sort_weight;
    }

    public void setSort_weight(Integer sort_weight) {
        this.sort_weight = sort_weight;
    }
}