package com.chen.mapper.extend;

import java.util.List;

import com.chen.entity.SkuPrice;
import com.chen.mapper.SkuPriceMapper;

public interface SkuPriceMapperExtend extends SkuPriceMapper{

	void insertBatch(List<SkuPrice> sku_price_list);
	
	List<SkuPrice> selectByGoods_id(String goods_id);
	
	void deleteByGoods_id(String goods_id);
}
