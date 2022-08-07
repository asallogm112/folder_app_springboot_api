package com.chen.entity;

import java.util.Date;

import lombok.Data;

@Data
public class SkuPrice {
    private Integer id;

    private String sku_price_id;

    private String goods_id;

    private String price;

    private String stock;

    private String sku_combine;

    private Date create_time;

    private Integer create_timestamp;

    private Date update_time;

    private Integer update_timestamp;
    
}