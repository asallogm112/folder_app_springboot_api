package com.chen.config;

import com.chen.entity.Image;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ImageUploadConfig {
    
    private String title;
    private String title_color = GlobalConfig.title_color;
    private boolean required;
    private String required_title; //外部不用设置, 内部做好了
    private String required_color; //外部不用设置, 内部做好了
    
    private String image_id;
    private List<Image> image_list = new ArrayList<>();
    private Integer max_select_count = GlobalConfig.max_upload_image;
    
    public void setRequired(boolean required) {
        this.required = required;
        if (required) {
            this.setRequired_title("(必填项)");
            this.setRequired_color(GlobalConfig.required_color);
        } else {
            this.setRequired_title("(选填项)");
            this.setRequired_color(GlobalConfig.optional_color);
        }
    }
}
