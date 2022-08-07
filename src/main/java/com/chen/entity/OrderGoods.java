package com.chen.entity;

import java.util.Date;

public class OrderGoods {
    private Integer id;

    private String order_id;

    private String user_id;

    private String goods_id;

    private String shop_id;

    private String sku_combine;

    private String add_price;

    private String sku_price_id;

    private Integer count;

    private String unit;

    private String address_id;

    private String express_id;

    private String express_name;

    private Date create_time;

    private Integer create_timestamp;

    private Date update_time;

    private Integer update_timestamp;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getGoods_id() {
        return goods_id;
    }

    public void setGoods_id(String goods_id) {
        this.goods_id = goods_id;
    }

    public String getShop_id() {
        return shop_id;
    }

    public void setShop_id(String shop_id) {
        this.shop_id = shop_id;
    }

    public String getSku_combine() {
        return sku_combine;
    }

    public void setSku_combine(String sku_combine) {
        this.sku_combine = sku_combine;
    }

    public String getAdd_price() {
        return add_price;
    }

    public void setAdd_price(String add_price) {
        this.add_price = add_price;
    }

    public String getSku_price_id() {
        return sku_price_id;
    }

    public void setSku_price_id(String sku_price_id) {
        this.sku_price_id = sku_price_id;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getAddress_id() {
        return address_id;
    }

    public void setAddress_id(String address_id) {
        this.address_id = address_id;
    }

    public String getExpress_id() {
        return express_id;
    }

    public void setExpress_id(String express_id) {
        this.express_id = express_id;
    }

    public String getExpress_name() {
        return express_name;
    }

    public void setExpress_name(String express_name) {
        this.express_name = express_name;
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
}