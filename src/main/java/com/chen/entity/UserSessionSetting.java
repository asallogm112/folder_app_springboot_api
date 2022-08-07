package com.chen.entity;

import lombok.Data;

@Data
public class UserSessionSetting {
	private Integer id;

	private String user_id;

	private String other_id;

	private String alias;

	private Integer mute_is_on;

	private Integer sticky_on_top;

	private Integer is_in_blacklist;

	private String chat_bg_url;

	private Integer is_shop;
}