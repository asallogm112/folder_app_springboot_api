package com.chen.mapper.extend;

import com.chen.entity.Goods;
import com.chen.entity.User;
import com.chen.entity.extend.GoodsExtend;
import com.chen.mapper.GoodsMapper;

import java.util.List;

public interface GoodsMapperExtend extends GoodsMapper{ 
    
    List<GoodsExtend> selectByShop_id(String shop_id);

	List<GoodsExtend> selectByCategory_id(String category_id);

	GoodsExtend selectByGoods_id(String goods_id);
	
	int update_goods_category_id(String category_id,List<String> goods_ids);
	
	int create_goods_selective(GoodsExtend goods);
	
	GoodsExtend select_progress_goods(User user);
	
	void updateSelectiveBy_id(Goods goods);
}