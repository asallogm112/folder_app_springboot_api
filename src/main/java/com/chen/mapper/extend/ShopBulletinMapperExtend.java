package com.chen.mapper.extend;

import java.util.List;

import com.chen.entity.extend.ShopBulletinExtend;
import com.chen.mapper.ShopBulletinMapper;

public interface ShopBulletinMapperExtend extends ShopBulletinMapper {

	ShopBulletinExtend selectByShop_id(String shop_id);

	List<ShopBulletinExtend> selectListByShop_id(String shop_id, int last_id, int page_size);
}
