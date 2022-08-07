package com.chen.controller;

import cn.hutool.core.util.RandomUtil;
import com.chen.entity.Goods;
import com.chen.entity.Shop;
import com.chen.mapper.extend.GoodsMapperExtend;
import com.chen.mapper.extend.ShopMapperExtend;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("test")
public class TestController {
    
    @Autowired
    ShopMapperExtend shopMapper;
    
    @Autowired
    GoodsMapperExtend goodsMapper;
    
    @RequestMapping("shop")
    public String shop() {
        
        Shop shop = new Shop();
        shop.setName("测试店铺: " + RandomUtil.randomString(5));
        shop.setShop_id(RandomUtil.randomString(4));
        shop.setUser_id(shop.getShop_id());
        shop.setCreate_timestamp((int) (System.currentTimeMillis() / 1000));
        shopMapper.insertSelective(shop);
        
        return "11";
    }
    
    @RequestMapping("goods")
    public String goods() {
        
        Goods goods = new Goods();
        goods.setTitle("测试商品: " + RandomUtil.randomString(5));
        goods.setShop_id(RandomUtil.randomString(4));
        goods.setGoods_id(RandomUtil.randomString(4));
        goods.setCreate_timestamp((int) (System.currentTimeMillis() / 1000));
        goodsMapper.insertSelective(goods);
        
        return "11";
    }
}
