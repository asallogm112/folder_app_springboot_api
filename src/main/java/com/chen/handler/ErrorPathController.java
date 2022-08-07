package com.chen.handler;

import com.chen.bo.ResponseData;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Controller
public class ErrorPathController implements ErrorController {
    
    @Override
    public String getErrorPath() {
        
        return "/error";
    }
    
    @RequestMapping(value = "/error")
    @ResponseBody
    public ResponseData errorApiHandler(HttpServletRequest request, HttpServletResponse response) {
        
        return ResponseData.error("路劲访问错误");
    }
    
}
