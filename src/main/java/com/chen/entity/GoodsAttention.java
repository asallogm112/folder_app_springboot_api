package com.chen.entity;

import java.util.Date;


public class GoodsAttention {
    private Integer id;

    private String goods_id;

    private String title;

    private String content;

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

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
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