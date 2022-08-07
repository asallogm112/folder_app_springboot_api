package com.chen.controller;

import com.chen.bo.HomeModel;
import com.chen.bo.HomeModel.CatalogModel;
import com.chen.bo.HomeModel.HomeBanner;
import com.chen.bo.ResponseData;
import com.chen.entity.HomeNavigate;
import com.chen.mapper.extend.HomeNavigateMapperExtend;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class HomeController {
    
    Logger logger = LoggerFactory.getLogger(this.getClass());
    
    @Autowired
    HomeNavigateMapperExtend homeNavigateMapper;
    
    @RequestMapping("/home")
    public ResponseData home() throws Exception {
        
        HomeModel result = new HomeModel();
        
        List<HomeBanner> banners = new ArrayList<>();
        HomeBanner b = new HomeBanner();
        b.setImage_url(
                "https://z1.muscache.cn/pictures/carson/carson-1580700791270/original/1e054f70-2ed1-49b8-a109-e56ec5c52041.jpg");
        
        banners.add(b);
        
        List<HomeNavigate> navigates = homeNavigateMapper.select_navigates();
        
        result.setNavigate_list(navigates);
        
        List<CatalogModel> catalogs = new ArrayList<>();
        
        CatalogModel cata = new CatalogModel();
        cata.setTitle("品牌折扣店 1111111");
        cata.setImgUrl(
                "https://z1.muscache.cn/pictures/carson/carson-1580700791270/original/1e054f70-2ed1-49b8-a109-e56ec5c52041.jpg");
        
        CatalogModel cata2 = new CatalogModel();
        cata2.setTitle("男士专区2222222");
        cata2.setImgUrl(
                "https://z1.muscache.cn/pictures/carson/carson-1581909690329/original/7f0fbd36-9e9a-4e7f-99ef-e36cd5371c1c.png");
        
        CatalogModel cata3 = new CatalogModel();
        cata3.setTitle("女士专区3333333");
        cata3.setImgUrl("https://gw.alicdn.com/bao/uploaded/i2/1044848665/O1CN01qe8hfV2DscRUT64Lq_!!0-item_pic.jpg");
        
        CatalogModel cata4 = new CatalogModel();
        cata4.setTitle("生活玩乐4");
        cata4.setImgUrl("https://gw.alicdn.com/bao/uploaded/i3/1638398546/O1CN01orGaV42D07MvNkiV2_!!0-item_pic.jpg");
        
        catalogs.add(cata);
        catalogs.add(cata2);
        catalogs.add(cata3);
        catalogs.add(cata4);
        
        result.setBanner_list(banners);
        result.setNavigate_list(navigates);
        result.setCatalog_list(catalogs);
        
        return ResponseData.success(result);
    }
    
    @RequestMapping("/new_home")
    public ResponseData new_home() throws Exception {
    
        ArrayList<Object> section_list = new ArrayList<>();
    
        float half_width = 0.5F;
        int height = 120 + 10;
        int half_height = 120 / 2;
        
        HomeMenu section_1_item_1 = new HomeMenu();
        section_1_item_1.setTitle("商场");
        section_1_item_1.setBg_color("383b4c");
        section_1_item_1.setWidth(half_width);
        section_1_item_1.setHeight(height);
    
        HomeMenu section_1_item_2 = new HomeMenu();
        section_1_item_2.setTitle("餐饮");
        section_1_item_2.setBg_color("a188b8");
        section_1_item_2.setWidth(half_width);
        section_1_item_2.setHeight(half_height);
    
        HomeMenu section_1_item_3 = new HomeMenu();
        section_1_item_3.setTitle("商圈");
        section_1_item_3.setBg_color("e6825d");
        section_1_item_3.setWidth(1);
        section_1_item_3.setHeight(half_height);
    
        HomeMenu section_1_item_4 = new HomeMenu();
        section_1_item_4.setTitle("男士");
        section_1_item_4.setBg_color("7587be");
        section_1_item_4.setWidth(half_width);
        section_1_item_4.setHeight(half_height);
    
        HomeMenu section_1_item_5 = new HomeMenu();
        section_1_item_5.setTitle("女士");
        section_1_item_5.setBg_color("c464a5");
        section_1_item_5.setWidth(half_width);
        section_1_item_5.setHeight(half_height);
        
        //advertise
        HomeMenu section_2_item_1 = new HomeMenu();
        section_2_item_1.setTitle("商家申请入驻");
        section_2_item_1.setBg_color("398188"); //ec583b red
        section_2_item_1.setWidth(1);
        section_2_item_1.setHeight(half_height);
        //end
        
        int small = 100;
        int large = 120;
        //waterfall
        HomeMenu fall_1 = new HomeMenu();
        fall_1.setTitle("专卖店");
        fall_1.setBg_color("7587be");
        fall_1.setWidth(half_width);
        fall_1.setHeight(small);
    
        HomeMenu fall_2 = new HomeMenu();
        fall_2.setTitle("酒店");
        fall_2.setBg_color("8f9cc3");
        fall_2.setWidth(0.5F);
        fall_2.setHeight(large);
    
        HomeMenu fall_3 = new HomeMenu();
        fall_3.setTitle("团购");
        fall_3.setBg_color("c0e0b4");
        fall_3.setWidth(half_width);
        fall_3.setHeight(110);
    
        HomeMenu fall_4 = new HomeMenu();
        fall_4.setTitle("直播");
        fall_4.setBg_color("ea5262");
        fall_4.setWidth(half_width);
        fall_4.setHeight(large);
    
        HomeMenu fall_5 = new HomeMenu();
        fall_5.setTitle("商城");
        fall_5.setBg_color("a188b8");
        fall_5.setWidth(half_width);
        fall_5.setHeight(large);
        
        ArrayList<Object> section_1 = new ArrayList<>();
        ArrayList<Object> section_2 = new ArrayList<>();
        ArrayList<Object> section_3 = new ArrayList<>();
        
        section_1.add(section_1_item_1);
        section_1.add(section_1_item_2);
        section_1.add(section_1_item_3);
        section_1.add(section_1_item_4);
        section_1.add(section_1_item_5);
    
        section_2.add(section_2_item_1);
        
        section_3.add(fall_1);
        section_3.add(fall_2);
        section_3.add(fall_3);
        section_3.add(fall_4);
        section_3.add(fall_5);
    
        section_list.add(section_1);
        section_list.add(section_2);
        section_list.add(section_3);
    
        return ResponseData.success(section_list);
    }
    
    @Data
    class HomeMenu {
        
        private String title;
    
        private String bg_url;
    
        private String bg_color;
    
        private String font_color;
    
        float width;
        int height;
        int type;
        int column;
    
        public void setWidth(float width) {
            this.width = width;
            if (width < 1){
                column = 2;
            }else{
                column = 1;
            }
        }
    
        public String getTitle_color() {
            return "ffffff";
        }
    }
}
