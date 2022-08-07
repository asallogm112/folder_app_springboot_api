package com.chen.bo;

import lombok.Data;

@Data
public class ParamBody<T> {

	private T body;
	private String user_id;
	private BaseParams base_params;

} 