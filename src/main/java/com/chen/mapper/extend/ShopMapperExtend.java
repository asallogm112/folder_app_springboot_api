package com.chen.mapper.extend;

import com.chen.entity.Shop;
import com.chen.entity.extend.ShopExtend;
import com.chen.mapper.ShopMapper;

public interface ShopMapperExtend extends ShopMapper {
	
	ShopExtend selectShopBy_id(String id);

	Integer is_shop(String shop_or_user_id);

	int updateSelectiveBy_id(Shop record);
}