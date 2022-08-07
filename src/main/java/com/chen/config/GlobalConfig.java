package com.chen.config;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;

public class GlobalConfig {
    
    public static String title_color = "222222";
    
    public static String required_color = "DE2F2F";
    public static String optional_color = "999999";
    
    public static String finished_color = "59B655";
    public static String unfinished_color = "DE2F2F";
    
    public static int max_upload_image = 9;
    public static int max_upload_video = 5;
    
    public static Snowflake getSlowFlake(){
        return IdUtil.getSnowflake(1, 1);
    }
}
