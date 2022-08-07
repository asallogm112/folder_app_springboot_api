package com.chen.bo;

import lombok.Data;

@Data
public class BaseParams {

	private String token;
	private String device_id;
	private String os;
	private String phone_name;
	private String phone_model;
	private String os_version;
	private String app_version;
	private String user_id;
}
