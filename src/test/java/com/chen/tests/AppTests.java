package com.chen.tests;

import cn.hutool.json.JSONObject;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.support.spring.FastJsonHttpMessageConverter;
import com.alibaba.fastjson.support.spring.FastJsonRedisSerializer;
import com.chen.WebApplication;
import com.chen.entity.Goods;
import com.chen.entity.Shop;
import com.chen.mapper.ShopMapper;
import com.chen.mapper.extend.GoodsMapperExtend;
import com.chen.mapper.extend.ShopMapperExtend;
import com.google.gson.Gson;
import com.mysql.cj.util.StringUtils;
import org.elasticsearch.client.RestHighLevelClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.elasticsearch.core.ElasticsearchRestTemplate;
import org.springframework.data.elasticsearch.core.document.Document;
import org.springframework.data.elasticsearch.core.mapping.IndexCoordinates;
import org.springframework.data.elasticsearch.core.query.UpdateQuery;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@SpringBootTest(classes = WebApplication.class)
class AppTests {
    
    @Autowired
    ShopMapperExtend shopMapper;
    
    @Autowired
    GoodsMapperExtend goodsMapper;
    
    
    @Test
    public void test() throws IOException {
    
    }
    
    
}


