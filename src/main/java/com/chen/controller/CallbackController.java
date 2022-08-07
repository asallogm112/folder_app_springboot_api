package com.chen.controller;

import cn.hutool.core.util.IdUtil;
import com.chen.config.AesUtil;
import com.chen.config.SrsCallback;
import com.chen.entity.Livestream;
import com.chen.mapper.extend.LivestreamMapperExtend;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;

@RestController
@RequestMapping("callback")
public class CallbackController {
    
    @Autowired
    LivestreamMapperExtend livestreamMapper;
    
    private int Srs_Auth_Succeed = 0;
    private int Srs_Auth_Failed = -1;
    
    @RequestMapping(value = "srs", method = RequestMethod.POST)
    public int callback(@RequestBody SrsCallback rtmp, HttpServletRequest request) {
        
        System.err.println("action: " + rtmp.getAction() + "app : " + rtmp.getApp()
                + " --- stream : ---" + rtmp.getStream());
        
        String requestParam = rtmp.getParam();
        HashMap<String, String> params_map = AesUtil.parseParam(requestParam);
        
        if (requestParam == null || requestParam.contains("test")) {
//            return Srs_Auth_Succeed;
        }
        
        //ts=xxx&nonce=xxx&user_id=xxx
        String token = params_map.getOrDefault("token", "");
        String nonce = params_map.getOrDefault("nonce", "");
        String ts = params_map.getOrDefault("ts", "");
        
        if (StringUtils.isEmpty(token) || StringUtils.isEmpty(nonce) || StringUtils.isEmpty(ts)) {
//            return Srs_Auth_Failed;
        }
        
        token = token.replace("0_0", "/");
        String decrypt = AesUtil.decrypt(token);
        
        if (StringUtils.isEmpty(decrypt)) {
//            return Srs_Auth_Failed;
        }
        
        HashMap<String, String> token_map = AesUtil.parseParam(decrypt);
        String nonce2 = token_map.get("nonce");
        String ts2 = token_map.get("ts");
        
        if (!nonce.equals(nonce2) || !ts.equals(ts2)) {
//            return Srs_Auth_Failed;
        }
        
        if ("on_publish".contains(rtmp.getAction())) {
            String live_id = IdUtil.getSnowflake(1, 1).nextIdStr();
            String group_id = IdUtil.getSnowflake(1, 1).nextIdStr();
            group_id = "gid:" + group_id;
            
            String user_id = token_map.get("user_id"); //user_id 鉴权
            
            String title = params_map.get("title");
            String cover_id = params_map.get("cover_id");
            
            String app = rtmp.getApp();
            String stream = rtmp.getStream();
            String vhost = rtmp.getVhost();
            String client_id = rtmp.getClient_id();
            String server_id = rtmp.getServer_id();
            String ip = rtmp.getIp();
            String tcUrl = rtmp.getTcUrl();
            String pageUrl = rtmp.getPageUrl();
            String action = rtmp.getAction();
            
            Livestream livestream = new Livestream();
            
            //10个 params
            livestream.setClient_id(client_id);
            livestream.setServer_id(server_id);
            livestream.setClient_ip(ip);
            livestream.setGroup_id(group_id);
            livestream.setVhost(vhost);
            livestream.setTc_url(tcUrl);
            livestream.setPage_url(pageUrl);
            livestream.setAction(action);
            livestream.setApp(app);
            livestream.setStream(stream);
            
            livestream.setLive_id(live_id);
            livestream.setTitle(title);
            livestream.setUser_id(user_id);
            livestream.setCover_id(cover_id);
            livestream.setCreate_timestamp((int) (System.currentTimeMillis() / 1000));
            livestreamMapper.insertSelective(livestream);
            
        } else if ("on_unpublish".contains(rtmp.getAction())) {
            Livestream livestream = new Livestream();
            livestream.setServer_id(rtmp.getServer_id());
            livestream.setApp(rtmp.getApp());
            livestream.setStream(rtmp.getStream());
            livestream.setIs_living(0); //is_living = 0
            
            livestreamMapper.update_unpublish(livestream);
        } else if ("on_play".contains(rtmp.getAction())) { //人数 + 1
            
        } else if ("on_close".contains(rtmp.getAction())) { //人数 - 1
        
        }
        return Srs_Auth_Succeed;
    }
}
