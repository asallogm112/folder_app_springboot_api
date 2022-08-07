package com.chen.mapper.extend;

import java.util.List;

import com.chen.entity.extend.GoodsCollectionExtend;
import com.chen.mapper.GoodsCollectionMapper;

public interface GoodsCollectionMapperExtend extends GoodsCollectionMapper {

	List<GoodsCollectionExtend> selectByUser_id(String user_id);

	int existsCollection(String user_id, String goods_id);

	void deleteCollection(String user_id, String goods_id);
}
