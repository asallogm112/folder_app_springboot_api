package com.chen.mapper.extend;

import java.util.List;

import com.chen.entity.SkuSpec;
import com.chen.entity.extend.SkuSpecExtend;
import com.chen.mapper.SkuSpecMapper;

public interface SkuSpecMapperExtend extends SkuSpecMapper{

	List<SkuSpecExtend> selectByGoods_id(String goods_id);
	
	void insertBatch(List<SkuSpec> record);
	
	void deleteByGoods_id(String goods_id);
	
}
