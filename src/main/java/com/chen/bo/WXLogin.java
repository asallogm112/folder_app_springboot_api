package com.chen.bo;

import lombok.Data;

@Data
public class WXLogin {

	String openid;
	String nickname;
	Integer sex;
	String city;
	String province;
	String headimgurl;
}
