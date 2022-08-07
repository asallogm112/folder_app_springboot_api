package com.chen.mapper.extend;

import java.util.List;

import com.chen.entity.UserOrder;
import com.chen.entity.extend.UserOrderExtend;
import com.chen.mapper.UserOrderMapper;

public interface UserOrderMapperExtend extends UserOrderMapper {

	// TODO 分页, 订单status 筛选条件
	List<UserOrderExtend> selectByUser_id(String user_id);

	UserOrderExtend selectByOrder_id(String user_id, String order_id);
	
	void updateOrderSelective(UserOrder record);
	
	List<UserOrderExtend> select_orders_of_shop(String user_id, String shop_id);
}
