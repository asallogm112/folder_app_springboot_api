package com.chen.entity;

import java.util.Date;

public class GoodsCollection {
    private Integer id;

    private String goods_id;

    private String user_id;

    private String shop_id;

    private String add_price;

    private Date create_time;

    private Integer create_timestamp;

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

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getShop_id() {
        return shop_id;
    }

    public void setShop_id(String shop_id) {
        this.shop_id = shop_id;
    }

    public String getAdd_price() {
        return add_price;
    }

    public void setAdd_price(String add_price) {
        this.add_price = add_price;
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