package com.chen.entity.extend;

import com.chen.entity.Goods;
import com.chen.entity.OrderGoods;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class OrderGoodsExtend extends OrderGoods{

	Goods goods;
}
