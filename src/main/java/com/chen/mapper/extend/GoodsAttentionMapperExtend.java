package com.chen.mapper.extend;

import java.util.List;

import com.chen.entity.GoodsAttention;
import com.chen.mapper.GoodsAttentionMapper;

public interface GoodsAttentionMapperExtend extends GoodsAttentionMapper{

	void insertBatch(List<GoodsAttention> attention_list);
}
