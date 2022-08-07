package com.chen.bo;

import lombok.Data;

@Data
public class ResponseData {
    
    public static int Session_Invalid = -100;
    // 返回消息提示(需要提示才赋值，否则为空)
    private String msg;
    
    // true or false (to do: has_error -> default = false)
    private boolean success;
    
    // 接口返回数据
    private Object data;
	
	private int code;
    
    private ResponseData() {
    }
    
    public static ResponseData success() {
        return ResponseData.success(null, null);
    }
    
    public static ResponseData success(String msg) {
        return ResponseData.success(msg, null);
    }
    
    public static ResponseData success(Object data) {
        return ResponseData.success(null, data);
    }
    
    public static ResponseData success(String msg, Object data) {
        
        ResponseData response = new ResponseData();
        response.success = true;
        if (msg == null) {
            msg = "";
        }
        response.msg = msg;
        response.data = data;
        return response;
    }
    
    public static ResponseData error(String msg) {
        
        ResponseData response = new ResponseData();
        response.success = false;
        response.msg = msg;
        return response;
    }
    
    public static ResponseData error(int code, String msg) {
        
        ResponseData response = new ResponseData();
        response.success = false;
        response.msg = msg;
		response.code = code;
        return response;
    }
}
