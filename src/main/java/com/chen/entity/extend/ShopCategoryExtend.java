package com.chen.entity.extend;

import java.util.ArrayList;
import java.util.List;

import com.chen.entity.ShopCategory;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class ShopCategoryExtend extends ShopCategory {

	private List<GoodsExtend> goods_list = new ArrayList<GoodsExtend>();
}