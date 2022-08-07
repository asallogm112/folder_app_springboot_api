package com.chen.handler;

import com.chen.bo.ResponseData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

//@ControllerAdvice
public class MyExceptionHandler {
	
	Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@ExceptionHandler(value = Exception.class)
	@ResponseBody
	public ResponseData exceptionHandler(Exception e) {
		
		logger.error(e.getMessage());
		return ResponseData.error("操作异常,请稍稍重试");
	}
}
