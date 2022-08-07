package com.chen.entity.extend;

import com.chen.entity.Goods;
import com.chen.entity.ShoppingCart;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class ShoppingCartExtend extends ShoppingCart {

	Goods goods;
	
}
