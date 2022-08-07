package com.chen.mapper.extend;

import java.util.List;

import com.chen.entity.HomeNavigate;
import com.chen.mapper.HomeNavigateMapper;

public interface HomeNavigateMapperExtend extends HomeNavigateMapper{ 
    
    List<HomeNavigate> select_navigates();
}