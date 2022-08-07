package com.chen.controller;

import cn.hutool.core.util.IdUtil;
import com.chen.bo.ResponseData;
import com.chen.entity.ShoppingCart;
import com.chen.entity.extend.GoodsExtend;
import com.chen.entity.extend.ShopExtend;
import com.chen.entity.extend.ShoppingCartExtend;
import com.chen.mapper.extend.GoodsMapperExtend;
import com.chen.mapper.extend.ImageMapperExtend;
import com.chen.mapper.extend.ShopMapperExtend;
import com.chen.mapper.extend.ShoppingCartMapperExtend;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("cart")
public class CartController {

	@Autowired
	ShoppingCartMapperExtend cartMapper;

	@Autowired
	ShopMapperExtend shopMapper;

	@Autowired
	GoodsMapperExtend goodsMapper;
	
	@Autowired
	ImageMapperExtend imageMapper;

	@PostMapping("add_to_cart")
	public ResponseData add_to_cart(@RequestBody ShoppingCart cart) {
		
		if (cart == null || cart.getUser_id() == null || cart.getGoods_id() == null) {
			return ResponseData.error("参数错误");
		}

		// 添加到购物车, 之前已经加过, 后面添加只增加 count
		List<ShoppingCartExtend> exists_list = cartMapper.selectByUser_idGoods_id(cart.getUser_id(),
				cart.getGoods_id());

		for (ShoppingCartExtend exists : exists_list) {
			if (exists != null && exists.getSku_combine() != null
					&& exists.getSku_combine().equals(cart.getSku_combine())) { // update count

				cart.setUpdate_timestamp((int)(System.currentTimeMillis() / 1000));

				exists.setCount(exists.getCount() + cart.getCount());
				cartMapper.updateByCartIdSelective(exists);

				return ResponseData.success("添加成功");
			}
		}

		cart.setCart_id(IdUtil.getSnowflake(1, 1).nextIdStr());
		cart.setUpdate_timestamp((int)(System.currentTimeMillis() / 1000));

		cartMapper.insertSelective(cart);

		return ResponseData.success("添加成功");
	}

	@PostMapping("update_cart")
	public ResponseData update_cart(@RequestBody ShoppingCart cart) {

		if (cart == null || cart.getCart_id() == null) {
			return ResponseData.error("id null");
		}
		if (cart != null && cart.getCount() > 10) {
			return ResponseData.error("最多购买10件");
		}

		cartMapper.updateByCartIdSelective(cart);

		return ResponseData.success("更新成功");
	}

	@RequestMapping("cart_list")
	public ResponseData user_cart_list(String user_id) {

		if (StringUtils.isEmpty(user_id)){
			return ResponseData.error("参数不合法");
		}
		List<ShoppingCartExtend> cartList = cartMapper.selectByUid(user_id);

		Map<String, List<ShoppingCartExtend>> filtered_shop_map = new HashMap<String, List<ShoppingCartExtend>>();

		for (int i = 0; i < cartList.size(); i++) {
			
			ShoppingCartExtend cart = cartList.get(i);
			List<ShoppingCartExtend> goods_list = filtered_shop_map.get(cart.getShop_id());
			
			if (goods_list == null) { //开始过滤
				goods_list = new ArrayList<ShoppingCartExtend>();
				filtered_shop_map.put(cart.getShop_id(), goods_list);
			}
			goods_list.add(cart);
		}

		List<Map<String, Object>> section_data_list = new ArrayList<>();

		for (String shop_id : filtered_shop_map.keySet()) { // 遍历所有 shop

			Map<String, Object> json = new HashMap<String, Object>();

			ShopExtend shop = shopMapper.selectShopBy_id(shop_id);
			
			shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));

			List<ShoppingCartExtend> goods_list = filtered_shop_map.get(shop_id);

			for (ShoppingCartExtend shop_cart_item : goods_list) {
				GoodsExtend goods = goodsMapper.selectByGoods_id(shop_cart_item.getGoods_id());
				
				goods.setCover_image(imageMapper.selectImageBy_id(goods.getCover_id()));
				
				shop_cart_item.setGoods(goods);
				
			}
			json.put("shop", shop);
			json.put("shop_goods_list", goods_list);
			section_data_list.add(json);
		}

		return ResponseData.success(section_data_list);
	}
}
