package com.chen.mapper.extend;

import java.util.List;

import com.chen.entity.ShoppingCart;
import com.chen.entity.extend.ShoppingCartExtend;
import com.chen.mapper.ShoppingCartMapper;

public interface ShoppingCartMapperExtend extends ShoppingCartMapper {

	List<ShoppingCartExtend> selectByUid(String user_id);

	// 添加到购物车, 之前已经加过, 后添加只增加 count
	List<ShoppingCartExtend> selectByUser_idGoods_id(String user_id, String goods_id);

	int updateByCartIdSelective(ShoppingCart record);

	List<ShoppingCartExtend> selectByCart_id_list(String user_id, String[] cart_id_list);
}
