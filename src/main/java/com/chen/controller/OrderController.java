package com.chen.controller;

import cn.hutool.core.util.IdUtil;
import com.alipay.easysdk.factory.Factory;
import com.alipay.easysdk.kernel.util.ResponseChecker;
import com.alipay.easysdk.payment.app.models.AlipayTradeAppPayResponse;
import com.chen.bo.ParamBody;
import com.chen.bo.ResponseData;
import com.chen.bo.TextStyle;
import com.chen.config.PayUtil;
import com.chen.entity.ExpressAddress;
import com.chen.entity.Goods;
import com.chen.entity.OrderGoods;
import com.chen.entity.SkuPrice;
import com.chen.entity.extend.*;
import com.chen.mapper.extend.*;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("order")
public class OrderController {

	@Autowired
	UserOrderMapperExtend orderMapper;

	@Autowired
	ExpressAddressMapperExtend addressMapper;

	@Autowired
	ShoppingCartMapperExtend cartMapper;

	@Autowired
	GoodsMapperExtend goodsMapper;

	@Autowired
	ShopMapperExtend shopMapper;

	@Autowired
	OrderGoodsMapperExtend orderGoodsMapper;

	@Autowired
	SkuPriceMapperExtend skuPriceMapper;

	@Autowired
	ImageMapperExtend imageMapper;

	@RequestMapping("confirm_order")
	public ResponseData confirm_order(String cart_id_list, String user_id) {

		// include: address section_list discount_list info_list

		Map<String, Object> result = new HashMap<>();

		ExpressAddress default_address = addressMapper.getDefaultAddress(user_id);

//		if (address == null) { //TODO
//
//		}

		List<Map<String, Object>> section_data_list = new ArrayList<>();

		Map<String, Object> address_map = new HashMap<String, Object>();
		address_map.put("default_address", default_address);
		section_data_list.add(address_map);

		result.put("section_data_list", section_data_list);

		String[] cart_id_array = cart_id_list.split(",");

		List<ShoppingCartExtend> select_cart_goods_list = cartMapper.selectByCart_id_list(user_id, cart_id_array);

		Map<String, List<ShoppingCartExtend>> filter_shop_map = new HashMap<String, List<ShoppingCartExtend>>();

		for (int i = 0; i < select_cart_goods_list.size(); i++) {

			ShoppingCartExtend cart = select_cart_goods_list.get(i);
			List<ShoppingCartExtend> shop_goods_list = filter_shop_map.get(cart.getShop_id());
			if (shop_goods_list == null) {
				shop_goods_list = new ArrayList<ShoppingCartExtend>();
				filter_shop_map.put(cart.getShop_id(), shop_goods_list);
			}
			shop_goods_list.add(cart);
		}

		for (String shop_id : filter_shop_map.keySet()) {

			Map<String, Object> json = new HashMap<String, Object>();

			ShopExtend shop = shopMapper.selectShopBy_id(shop_id);
			
			List<ShoppingCartExtend> cart_list = filter_shop_map.get(shop_id);

			for (ShoppingCartExtend shop_goods : cart_list) {

				GoodsExtend goods = goodsMapper.selectByGoods_id(shop_goods.getGoods_id());
				goods.setCover_image(imageMapper.selectImageBy_id(goods.getCover_id()));
				shop_goods.setGoods(goods);
			}
			shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));
			json.put("shop", shop);
			json.put("shop_goods_list", cart_list);
			section_data_list.add(json);
		}

		List<Map<String, Object>> order_info_list = new ArrayList<>();

		result.put("order_info_list", order_info_list);

		Map<String, Object> order_info_1 = new HashMap<>();
		order_info_list.add(order_info_1);

		order_info_1.put("key", "商品金额");
		order_info_1.put("value", "¥1000");

		Map<String, Object> order_info_2 = new HashMap<>();
		order_info_list.add(order_info_2);

		order_info_2.put("key", "运费");
		order_info_2.put("value", "¥100");

		if (order_info_1.get("a") == null) {

			Map<String, Object> order_info_3 = new HashMap<>();
			order_info_list.add(order_info_3);
			order_info_3.put("key", "优惠");
			order_info_3.put("value", "-¥100");
		}

		return ResponseData.success(result);
	}

	@PostMapping("buy_now")
	public ResponseData buy_now(@RequestBody ShoppingCartExtend cart) {

		if (cart == null || cart.getUser_id() == null || cart.getGoods_id() == null) {
			return ResponseData.error("参数错误");
		}

		Map<String, Object> result = new HashMap<>();

		ExpressAddress default_address = addressMapper.getDefaultAddress(cart.getUser_id());

//		if (address == null) { //TODO
//
//		}

		List<Map<String, Object>> section_data_list = new ArrayList<>();

		Map<String, Object> address_map = new HashMap<String, Object>();
		address_map.put("default_address", default_address);
		section_data_list.add(address_map);

		result.put("section_data_list", section_data_list);

		Map<String, Object> json = new HashMap<String, Object>();

		ShopExtend shop = shopMapper.selectShopBy_id(cart.getShop_id());

		List<ShoppingCartExtend> shop_goods_list = new ArrayList<ShoppingCartExtend>();

		shop_goods_list.add(cart);

		shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));
		json.put("shop", shop);
		json.put("shop_goods_list", shop_goods_list);
		section_data_list.add(json);

		List<Map<String, Object>> order_info_list = new ArrayList<>();

		result.put("order_info_list", order_info_list);

		Map<String, Object> order_info_1 = new HashMap<>();
		order_info_list.add(order_info_1);

		order_info_1.put("key", "商品金额");
		order_info_1.put("value", "¥1000");

		Map<String, Object> order_info_2 = new HashMap<>();
		order_info_list.add(order_info_2);

		order_info_2.put("key", "运费");
		order_info_2.put("value", "¥100");

		if (order_info_1.get("a") == null) {

			Map<String, Object> order_info_3 = new HashMap<>();
			order_info_list.add(order_info_3);
			order_info_3.put("key", "优惠");
			order_info_3.put("value", "-¥100");
		}

		return ResponseData.success(result);
	}

	@RequestMapping(method = RequestMethod.POST, value = "create_order")
	public ResponseData create_order(@RequestBody ParamBody<List<UserOrderExtend>> params) {

		List<UserOrderExtend> order_list = params.getBody();

		Integer timestamp = (int) (System.currentTimeMillis() / 1000);

		// 生成订单 流水号 trade_no

		SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");
		String format = df.format(new Date());

		String user_id = params.getBase_params().getUser_id();

		String substring = user_id.substring(0, 5);

		String trade_no = format + substring; // TODO 订单 流水号 临时

		// 计算 total amount (price 根据选择的 sku_combine, sku_price_id 计算 , 不根据前台传的值)
		double total_amount = 0;

		for (UserOrderExtend order : order_list) {

			String order_id = IdUtil.getSnowflake(1, 1).nextIdStr();

			order.setOrder_id(order_id);
			order.setCreate_timestamp(timestamp);
			order.setUpdate_timestamp(timestamp);
			order.setPay_trade_no(trade_no);
			order.setOrder_status("待付款");
			order.setStatus_code(0);

			List<OrderGoodsExtend> order_goods_list = order.getOrder_goods_list();

			for (OrderGoods order_goods : order_goods_list) {

				// TODO 没有 _sku_ 商品
				if (order_goods.getSku_price_id() == null) {

					Goods goods = goodsMapper.selectByGoods_id(order_goods.getGoods_id());
					BeanUtils.copyProperties(goods, order_goods);

					order_goods.setAdd_price(goods.getPrice());

					total_amount += Double.parseDouble(goods.getPrice()) * order_goods.getCount();
				} else {

					SkuPrice skuPrice = skuPriceMapper
							.selectByPrimaryKey(Integer.parseInt(order_goods.getSku_price_id()));

					if (skuPrice == null) {
						return ResponseData.error("商品sku错误");
					}

					Goods goods = goodsMapper.selectByGoods_id(order_goods.getGoods_id());
					BeanUtils.copyProperties(goods, order_goods);

					order_goods.setSku_combine(skuPrice.getSku_combine());
					order_goods.setAdd_price(skuPrice.getPrice());
					// price * count
					total_amount += Double.parseDouble(skuPrice.getPrice()) * order_goods.getCount();
				}

				order.setUser_id(order_goods.getUser_id());

				order_goods.setOrder_id(order_id);

				order_goods.setCreate_timestamp(timestamp);
				order_goods.setUpdate_timestamp(timestamp);

				orderGoodsMapper.insertSelective(order_goods);
			}

			order.setTotal_amount(total_amount);
			orderMapper.insertSelective(order);
		}

		if (params.hashCode() == 0) {

			this.wx_pay(trade_no, trade_no, trade_no);
		} else {

			this.alipay_pay(trade_no, trade_no, trade_no);
		}

		// alipay_sdk=alipay-easysdk-java&app_id=2021001196653833&biz_content=
		// {"body":"6807-夏季新款修身小脚西裤轻薄透气面料","business_params":"{\"outTradeRiskInfo\":\"{}\"}",
		// "extend_params":{"specified_seller_name":""},"out_trade_no":"12105090192188298123",
		// "product_code":"QUICK_MSECURITY_PAY","seller_id":"2088931779499260",
		// "subject":"小店-订单编号4795212934525296460",
		// "time_expire":"2021-05-09
		// 21:44:24","total_amount":"69.90"}&charset=utf-8&format=json
		// &method=alipay.trade.app.pay&notify_url=
		// https://api-cpc.snssdk.com/gateway/payment/callback/alipay/notify/pay
		// &sign=OR2VPN6vDtYMaY0L2D8sMWVg4gwg5Ga2eelJagq2B8p5/DH3NEW+OuZLbHVLkQnsu31iwcEoNoecqrTyErbZTqDf5C0RuKaimiiUy7
		// tDT5Wn+n8bH1R77VEBMwv1l2chWUVpAxGIp5GAZw8zNNhZvOlbsvEvup9m4IoRB5fS1dzWrS5UvaU/UM8YU6Zf0xVztS9t1O2SRcTFgnIrH/
		// lvhwciwpOFGX8Y7D2GqEPIOlntivhH33/EMBTGKkZMrPPo3pGnrSzrorwx/K9Ac7Zie9mrlU6k2yWpwGEapptTsQfIRycc20NjNSUnbqhc
		// XssfWM5/6J9wopBCoNPbFwdCxg==&sign_type=RSA2&timestamp=2021-05-09
		// 21:39:24&version=1.0

		// order_info ========
		// https://ec.snssdk.com/order/ajaxorderinfo?version_code=15.7.0&js_sdk_version=2.6.0.7
		// &tma_jssdk_version=2.6.0.7&app_name=aweme&app_version=15.7.0&vid=AC953577-CF2F-43F6-BB23-83B6D2803509
		// &device_id=1776430555603863&channel=App%20Store&slide_guide_has_shown=1&mcc_mnc=&aid=1128&minor_status=0
		// &screen_width=750&openudid=1ac4877ffdb8e12be52e6c4d29d7113c5610ff83&cdid=347FFB20-248F-4651-A97B-EFDF4EB61D90
		// &os_api=18&ac=WIFI&os_version=13.5.1&appTheme=dark&device_platform=iphone&build_number=157011&is_vcd=1
		// &device_type=iPhone9,1&iid=1724486799866972&idfa=B7F18EEE-6D2A-4C2B-A0E6-A3C64B62D52D&id=4795212934525296460
		// &b_type_new=2&device_id=1776430555603863&aid=1128&request_tag_from=h5

		// https://ec.snssdk.com/order/newcreate?ac=MOBILE&device_platform=iphone&device_type=iPhone%207&can_queue=1&b_type_new=2&ac=MOBILE
		// &b_type_new=2&can_queue=1&device_platform=iphone&device_type=iPhone%207&version_code=15.7.0&js_sdk_version=2.6.0.7&tma_jssdk_version=
		// 2.6.0.7&app_name=aweme&app_version=15.7.0&vid=AC953577-CF2F-43F6-BB23-83B6D2803509&device_id=1776430555603863&channel=App%20Store&
		// slide_guide_has_shown=1&mcc_mnc=&aid=1128&minor_status=0&screen_width=750&openudid=1ac4877ffdb8e12be52e6c4d29d7113c5610ff83
		// &cdid=347FFB20-248F-4651-A97B-EFDF4EB61D90&os_api=18&ac=WIFI&os_version=13.5.1&appTheme=dark&device_platform=iphone&build_number
		// =157011&is_vcd=1&device_type=iPhone9,1&iid=1724486799866972&idfa=B7F18EEE-6D2A-4C2B-A0E6-A3C64B62D52D
		return ResponseData.success("goods_id : " + total_amount);
	}

	@RequestMapping("order_list")
	public ResponseData user_order_list(String user_id) {

		List<UserOrderExtend> order_list = orderMapper.selectByUser_id(user_id);

		for (UserOrderExtend order : order_list) {

			ShopExtend shop = shopMapper.selectShopBy_id(order.getShop_id());
			shop.setAvatar_image(imageMapper.selectImageBy_id(shop.getAvatar_id()));
			order.setShop(shop);

			for (OrderGoodsExtend orderGoods : order.getOrder_goods_list()) {

				GoodsExtend goods = goodsMapper.selectByGoods_id(orderGoods.getGoods_id());
				goods.setCover_image(imageMapper.selectImageBy_id(goods.getCover_id()));
				orderGoods.setGoods(goods);
			}

			this.handle_order_btn_status(order);
		}

		return ResponseData.success(order_list);
	}

	private UserOrderExtend handle_order_btn_status(UserOrderExtend order) {

		List<TextStyle> btn_list = new ArrayList<>();
		if (order.getStatus_code() == -1) { // 已取消订单

			order.setOrder_status("已取消");
			btn_list.add(TextStyle.getDefaultStyle("再次购买"));
			btn_list.add(TextStyle.getColorStyle("删除订单", "#AAAAAA", "#EAEAEA", "#FFFFFF"));

		} else if (order.getStatus_code() == 0) { // 待付款

			order.setOrder_status("待付款");
			btn_list.add(TextStyle.getDefaultStyle("继续支付"));
			btn_list.add(TextStyle.getColorStyle("取消订单", "#AAAAAA", "#EAEAEA", "#FFFFFF"));
			btn_list.add(TextStyle.getColorStyle("修改地址", "#AAAAAA", "#EAEAEA", "#FFFFFF"));

		} else if (order.getStatus_code() == 1) { // 已付款, 待发货

			order.setOrder_status("已付款, 待发货");
			btn_list.add(TextStyle.getDefaultStyle("申请退款"));
			btn_list.add(TextStyle.getColorStyle("查看物流", "#AAAAAA", "#EAEAEA", "#FFFFFF"));

		} else if (order.getStatus_code() == 2) { // 已经 发货

			order.setOrder_status("已发货");
			btn_list.add(TextStyle.getDefaultStyle("确认收货"));
			btn_list.add(TextStyle.getColorStyle("查看物流", "#AAAAAA", "#EAEAEA", "#FFFFFF"));

		} else if (order.getStatus_code() == 3) { // 系统 自动确认收货

			order.setOrder_status("交易完成");
			btn_list.add(TextStyle.getDefaultStyle("发表评价"));
			btn_list.add(TextStyle.getColorStyle("再次购买", "#AAAAAA", "#EAEAEA", "#FFFFFF"));
			btn_list.add(TextStyle.getColorStyle("删除订单", "#AAAAAA", "#EAEAEA", "#FFFFFF"));

		} else if (order.getStatus_code() == 4) { // 用户 确认收货

			order.setOrder_status("交易完成");
			btn_list.add(TextStyle.getDefaultStyle("发表评价"));
			btn_list.add(TextStyle.getColorStyle("再次购买", "#AAAAAA", "#EAEAEA", "#FFFFFF"));
			btn_list.add(TextStyle.getColorStyle("删除订单", "#AAAAAA", "#EAEAEA", "#FFFFFF"));

		}
		order.setBtn_list(btn_list);

		return order;
	}

	private Object wx_pay(String out_trade_no, String subject, String total_amount) {

		return null;
	}

	private Object alipay_pay(String out_trade_no, String subject, String total_amount) {

		try {
			PayUtil.init();
			AlipayTradeAppPayResponse response = Factory.Payment.App().pay("订单支付", out_trade_no, total_amount);

			// 3. 处理响应或异常
			if (ResponseChecker.success(response)) {
				System.out.println("调用成功");
			} else {
				System.err.println("调用失败，原因 ：");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	// 微信 支付宝 支付成功 回调
	@GetMapping("pay_notify")
	public ResponseData pay_notify(String trade_no, String order_id, String user_id) {

		if (user_id == null || order_id == null) {
			return ResponseData.error("参数错误");
		}

		UserOrderExtend order = orderMapper.selectByOrder_id(user_id, order_id);

		if (order == null) {
			return ResponseData.error("订单不存在 或 已删除");
		}

		order.setOrder_status("已付款,待发货");
		order.setStatus_code(UserOrderExtend.Paid_To_Send);

		orderMapper.updateOrderSelective(order);

		this.handle_order_btn_status(order);

		return ResponseData.success(order);
	}

	@GetMapping("confirm_delivery")
	public ResponseData confirm_delivery(String order_id, String user_id) {

		if (user_id == null || order_id == null) {
			return ResponseData.error("参数错误");
		}

		UserOrderExtend order = orderMapper.selectByOrder_id(user_id, order_id);

		if (order == null) {
			return ResponseData.error("订单不存在 或 已删除");
		}

		order.setOrder_status("交易完成");
		order.setStatus_code(UserOrderExtend.Done_By_User);

		orderMapper.updateOrderSelective(order);

		this.handle_order_btn_status(order);

		return ResponseData.success(order);
	}

	@GetMapping("order_list_of_shop")
	public ResponseData order_list_of_shop(String shop_id) {
		
		List<UserOrderExtend> orders = orderMapper.selectByUser_id(shop_id);
		return ResponseData.success(orders);
	}

}
