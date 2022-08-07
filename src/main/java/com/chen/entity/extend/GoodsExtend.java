package com.chen.entity.extend;

import com.chen.entity.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
public class GoodsExtend extends Goods {

	private int index;
	
	private Shop shop; //商品所属的 店铺
	
	private Image cover_image;
	private List<Image> video_list;
	
	private List<Image> banner_list;

	private List<Image> detail_image_list;

	private List<GoodsPromotion> promotion_list;

	private List<GoodsAttention> attention_list;

	private List<SkuSpecExtend> sku_spec_list;

	private List<SkuPrice> sku_price_list;
	
}