package com.awesomecopilot.sharding.service;

import com.awesomecopilot.orm.dao.EntityOperations;
import com.awesomecopilot.sharding.entity.OrderEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Service
@Transactional
public class OrderService {

	@Autowired
	private EntityOperations entityOperations;

	public void createOrder() {
		List<OrderEntity> orders = generateSampleOrders();
		entityOperations.persist(orders);
	}

	private static List<OrderEntity> generateSampleOrders() {
		// 模拟真实商品列表
		String[] popularItems = {
				"PROD_1001_SMARTPHONE",
				"PROD_2002_LAPTOP",
				"PROD_3003_HEADPHONES",
				"PROD_4004_SMARTWATCH",
				"PROD_5005_TABLET",
				"PROD_6006_CAMERA",
				"PROD_7007_GAMING_CONSOLE",
				"PROD_8008_FITNESS_BAND"
		};

		// 订单状态: 0=待支付, 1=已支付, 2=已发货, 3=已完成, 4=已取消
		return Arrays.asList(
				// 电子产品订单
				createOrder(1001, popularItems[0], 1, 799900, 3, "2023-05-12T10:30:00Z"),
				createOrder(1001, popularItems[2], 2, 259800, 3, "2023-05-15T14:22:00Z"),

				// 高价值订单
				createOrder(2015, popularItems[1], 1, 1299900, 2, "2023-06-01T09:15:00Z"),

				// 多商品订单
				createOrder(3078, popularItems[3], 1, 29900, 1, "2023-06-05T16:45:00Z"),
				createOrder(3078, popularItems[5], 1, 459500, 0, "2023-06-10T11:20:00Z"),

				// 取消的订单
				createOrder(4223, popularItems[4], 1, 329000, 4, "2023-06-03T19:30:00Z"),

				// 近期订单
				createOrder(5331, popularItems[6], 1, 449000, 1, "2023-06-11T08:15:00Z"),
				createOrder(5331, popularItems[7], 3, 89700, 2, "2023-06-12T13:40:00Z"),

				// 低价促销订单
				createOrder(6890, "PROD_9009_PHONE_CASE", 5, 24975, 3, "2023-05-28T17:20:00Z"),

				// 大宗采购
				createOrder(7524, "PROD_1010_OFFICE_SUPPLY", 50, 199500, 3, "2023-05-20T10:00:00Z")
		);
	}

	private static OrderEntity createOrder(int userId, String commodityCode,
	                                       int count, int money, int status,
	                                       String timestamp) {
		OrderEntity order = new OrderEntity();
		// 注意：实际保存时ID由雪花算法生成，这里设为null
		order.setId(null);
		order.setUserId(userId);
		order.setCommodityCode(commodityCode);
		order.setCount(count);
		order.setMoney(money);
		order.setStatus(status);

		// 如果需要添加时间戳（需先添加时间字段）
		// order.setCreatedAt(Instant.parse(timestamp));

		return order;
	}
}
