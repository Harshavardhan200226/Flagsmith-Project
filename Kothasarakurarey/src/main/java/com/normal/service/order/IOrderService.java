package com.normal.service.order;

import java.util.List;

import com.normal.dto.OrderDTO;
import com.normal.model.Order;

public interface IOrderService {
	 Order placeOrder(Long userId);
	 OrderDTO getOrder(Long orderId);
	 List<OrderDTO> getUserOrders(Long userId);
}
