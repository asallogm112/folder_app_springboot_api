package com.chen.controller;

import com.chen.bo.ResponseData;
import com.chen.entity.GlobalPushSetting;
import com.chen.entity.UserSessionSetting;
import com.chen.mapper.extend.GlobalPushSettingMapperExtend;
import com.chen.mapper.extend.ShopMapperExtend;
import com.chen.mapper.extend.UserSessionSettingMapperExtend;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("msg")
public class MsgController {
    
    @Autowired
    UserSessionSettingMapperExtend sessionSettingMapper;
    
    @Autowired
    GlobalPushSettingMapperExtend globalPushSettingMapper;
    
    @Autowired
    ShopMapperExtend shopMapper;
    
    @RequestMapping("user_info_list")
    public ResponseData moment_list(int id) { // message tab
        
        return ResponseData.success();
    }
    
    @PostMapping("update_session_settings")
    public ResponseData session_settings_update(@RequestBody UserSessionSetting settings) {
        
        try {
            sessionSettingMapper.updateBySelective(settings);
        } catch (Exception e) {
            return ResponseData.error("设置失败");
        }
        return ResponseData.success();
    }
    
    @RequestMapping("get_session_settings")
    public ResponseData get_session_settings(String user_id, String other_id) {
        
        UserSessionSetting session_settings = sessionSettingMapper.selectById(user_id, other_id);
        
        if (session_settings == null) {
            session_settings = new UserSessionSetting();
            session_settings.setUser_id(user_id);
            session_settings.setOther_id(other_id);
            sessionSettingMapper.insertSelective(session_settings);
        }
        
        Integer shop = shopMapper.is_shop(other_id);
        
        if (shop != null && shop > 0) {
            session_settings.setIs_shop(1);
        }
        
        return ResponseData.success(session_settings);
    }
    
    @PostMapping("update_global_push_settings")
    public ResponseData update_global_push_settings(@RequestBody GlobalPushSetting settings) {
        
        try {
            globalPushSettingMapper.updateSelective(settings);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseData.error("设置失败");
        }
        return ResponseData.success("更新成功");
    }
    
    @RequestMapping("get_global_push_settings")
    public ResponseData get_global_push_settings(String user_id) {
        
        if (StringUtils.isEmpty(user_id)) {
            return ResponseData.error("push_settings : user_id错误");
        }
        GlobalPushSetting user_setting = globalPushSettingMapper.selectById(user_id);
        
        if (user_setting == null) {
            user_setting = new GlobalPushSetting();
            
            user_setting.setUser_id(user_id);
            int id = globalPushSettingMapper.insertSelective(user_setting);
            user_setting = globalPushSettingMapper.selectByPrimaryKey(id);
        }
        return ResponseData.success(user_setting);
    }
}
