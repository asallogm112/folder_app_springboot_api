package com.chen.mapper.extend;

import com.chen.entity.SearchHistory;
import com.chen.mapper.SearchHistoryMapper;

import java.util.List;

public interface SearchHistoryMapperExtend extends SearchHistoryMapper {
    
    List<SearchHistory> selectByUser_id(String user_id);
    
    List<SearchHistory> selectByDevice_id(String device_id);
    
    void clearById(String user_id, String device_id);
    
    void deleteById(String user_id, String device_id, String id);
    
}
