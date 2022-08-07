package com.chen;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan(basePackages = { "com.chen.mapper", "com.chen.mapper.extend" })
public class WebApplication { // WebMvcConfigurer HandlerInterceptorAdapter
	
	public static void main(String[] args) {
		
		SpringApplication application = new SpringApplication(WebApplication.class);
		
		application.setBannerMode(Banner.Mode.OFF);
		application.setLogStartupInfo(false);
		application.run(args);

//		SpringApplication.run(WebApplication.class, args);//2022-01-17 ->2022-02-17
	}

}
