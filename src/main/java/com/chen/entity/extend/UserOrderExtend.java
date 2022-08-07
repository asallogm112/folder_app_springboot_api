package com.chen.entity.extend;

import java.util.List;

import com.chen.bo.TextStyle;
import com.chen.entity.Shop;
import com.chen.entity.UserOrder;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class UserOrderExtend extends UserOrder{

    public static final Integer Done_By_User = 4;

	public static final Integer Paid_To_Send = 3;
    
	List<OrderGoodsExtend> order_goods_list;
	
	List<TextStyle> btn_list;
	
	Shop shop;
}
