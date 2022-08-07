package com.chen.config;

import lombok.Data;

@Data
public class SrsCallback {
    String server_id;
    String action;
    String client_id;
    String ip;
    String vhost;
    String app;
    String stream;
    String param;
    String tcUrl;
    String pageUrl;
}
