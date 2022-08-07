package com.chen.config;

import lombok.Data;

@Data
public class CreateProgressConfig {
    private String title;
    private String title_color = GlobalConfig.title_color;
    
    private boolean required;
    private String required_title;
    private String required_color;
    
    private boolean finished;
    private String status;
    private String status_color;
    private String param; //db_column, key, field
    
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
    
    public void setFinished(boolean finished) {
        this.finished = finished;
        if (finished) {
            this.setStatus("已完成");
            this.setStatus_color(GlobalConfig.finished_color);
        } else {
            this.setStatus("未完成");
            this.setStatus_color(GlobalConfig.unfinished_color);
        }
    }
}
