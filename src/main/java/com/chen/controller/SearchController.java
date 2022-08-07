package com.chen.controller;

import cn.hutool.extra.servlet.ServletUtil;
import com.alibaba.fastjson.JSON;
import com.chen.bo.BaseParams;
import com.chen.bo.ResponseData;
import com.chen.entity.SearchHistory;
import com.chen.entity.extend.ShopExtend;
import com.chen.mapper.extend.ImageMapperExtend;
import com.chen.mapper.extend.SearchHistoryMapperExtend;
import com.chen.mapper.extend.ShopMapperExtend;
import com.google.gson.Gson;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.elasticsearch.search.sort.SortOrder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("search")
public class SearchController {
    Logger logger = LoggerFactory.getLogger(SearchController.class);
    
    Gson gson = new Gson();
    
    @Autowired
    RestHighLevelClient client;
    
    @Autowired
    ImageMapperExtend imageMapper;
    
    @Autowired
    SearchHistoryMapperExtend historyMapper;
    
    @Autowired
    ShopMapperExtend shopMapper;
    
    int nThread = Runtime.getRuntime().availableProcessors();
    
    ThreadPoolExecutor pool = new ThreadPoolExecutor(nThread, nThread * 2, 30, TimeUnit.SECONDS, new LinkedBlockingDeque<>(10));
    
    @RequestMapping("keywords")
    public ResponseData keywords(HttpServletRequest request, BaseParams baseParams, String keywords, String city_id, String area_id) {
        
        if (StringUtils.isEmpty(keywords)) {
            return ResponseData.error("参数不合法");
        }
        
        String finalKeywords = keywords;
        pool.execute(new Runnable() {
            @Override
            public void run() {
                //插入记录
                String user_id = baseParams.getUser_id();
                String device_id = baseParams.getDevice_id();
                SearchHistory searchHistory = new SearchHistory();
                searchHistory.setText(finalKeywords);
                searchHistory.setCreate_timestamp((int) System.currentTimeMillis());
                searchHistory.setUser_id(user_id);
                searchHistory.setDevice_id(device_id);
                searchHistory.setIp(ServletUtil.getClientIP(request, null));
                historyMapper.insertSelective(searchHistory);
            }
        });
        
        keywords = keywords.toLowerCase(Locale.ENGLISH);
        
        // TODO: 2022/7/3   index_goods
        SearchRequest searchRequest = new SearchRequest("index_shop");
        SearchSourceBuilder sourceBuilder = new SearchSourceBuilder();
        
        if (keywords.matches("^[a-zA-Z]*")) { //hjfd => 恒记饭店
            
            sourceBuilder.query(QueryBuilders.wildcardQuery("first_letters", keywords + "*"));
            
        } else if (com.mysql.cj.util.StringUtils.isStrictlyNumeric(keywords) && sourceBuilder == null) {
            sourceBuilder.query(QueryBuilders.termQuery("num_code", keywords));
        } else {
            
            //name keywords num_code  tags
            String[] fields = {"title", "name", "search_keywords", "num_code", "tags", "keywords"};
            sourceBuilder.query(QueryBuilders.multiMatchQuery(keywords, fields));
        }
    
        sourceBuilder.sorts();
        sourceBuilder.sort("create_timestamp", SortOrder.ASC);
        searchRequest.source(sourceBuilder);
        
        try {
            SearchResponse resp = client.search(searchRequest, RequestOptions.DEFAULT);
            
            ArrayList results = new ArrayList<>();
            
            for (SearchHit hit : resp.getHits().getHits()) {
                
                Map<String, Object> sourceAsMap = hit.getSourceAsMap();
                sourceAsMap.remove("create_time");
                sourceAsMap.remove("update_time");
                ShopExtend shop = gson.fromJson(JSON.toJSONString(sourceAsMap), ShopExtend.class);
    
                shop.setVr_image_list(imageMapper.selectImageListBy_id(shop.getVr_image_id()));
                if (shop.getVr_image_list().size() == 0){
                    shop.setBanner_list(imageMapper.selectImageListBy_id(shop.getBanner_id()));
                }
                
                shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));
                results.add(shop);
            }
            return ResponseData.success(results);
            
        } catch (Exception e) {
            logger.error(e.getMessage());
            e.printStackTrace();
            // TODO: 2022/7/12
            //shopMapper.selectShopBy_id("");
            
            return ResponseData.error("请求超时");
        }
    }
    
    @RequestMapping("search_histories")
    public ResponseData search_histories(String user_id, String device_id) throws IOException {
        
        List<SearchHistory> histories;
        if (StringUtils.isEmpty(user_id)) {
            histories = historyMapper.selectByDevice_id(device_id);
        } else {
            histories = historyMapper.selectByUser_id(user_id);
        }
        Map<Object, Object> result = new HashMap<>();
    
        result.put("default_display_size", 2);
        result.put("histories", histories);
        
        // TODO: 2022/7/11  猜你想搜 guess
        return ResponseData.success(result);
    }
    
    @RequestMapping("clear_histories")
    public ResponseData clear_histories(String user_id, String device_id) {
        
        if (StringUtils.isEmpty(user_id)) {
            historyMapper.clearById(null, device_id);
        } else {
            historyMapper.clearById(user_id, null);
        }
        return ResponseData.success("清除成功");
    }
    
    @RequestMapping("delete_history")
    public ResponseData delete_history(String user_id, String device_id, String id) {
        
        if (StringUtils.isEmpty(user_id)) {
            historyMapper.deleteById(null, device_id,id);
        } else {
            historyMapper.deleteById(user_id, null,id);
        }
        return ResponseData.success();
    }
    
    //这个版本暂时不做
    @RequestMapping("search_goods_within_shop")
    public ResponseData search_goods_within_shop(String shop_id, String keyword) throws IOException {
        
        SearchRequest searchRequest = new SearchRequest("index_goods");
        
        SearchSourceBuilder sourceBuilder = new SearchSourceBuilder();
        
        BoolQueryBuilder boolQuery = QueryBuilders.boolQuery();
        boolQuery.filter(QueryBuilders.termQuery("shop_id", shop_id));
        boolQuery.should(QueryBuilders.matchQuery("name", keyword));
        
        sourceBuilder.query(boolQuery);
        
        searchRequest.source(sourceBuilder);
        SearchResponse resp = client.search(searchRequest, RequestOptions.DEFAULT);
        
        for (SearchHit hit : resp.getHits().getHits()) {
        
        }
        return ResponseData.success();
    }
}
