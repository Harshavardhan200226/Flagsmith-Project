package com.normal.service.order;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.normal.dto.OrderDTO;
import com.normal.model.Cart;
import com.normal.model.Order;
import com.normal.model.OrderItem;
import com.normal.model.Product;
import com.normal.repository.OrderRepository;
import com.normal.repository.ProductRepository;
import com.normal.service.cart.CartService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService implements IOrderService {
	private final OrderRepository orderRepository;
	private final ProductRepository productRepository;
	private final CartService cartService;
	private final ModelMapper modelMapper;
	@Transactional
	@Override
	public Order placeOrder(Long userId) {
		Cart cart=cartService.getCartByUserId(userId);
		Order order=createOrder(cart);
		List<OrderItem> orderItemList=createOrderItems(order, cart);
		order.setOrderItems(new HashSet<>(orderItemsList));
		order.setTotalAmount(calculateTotalAmount(orderItemList));
		Order savedOrder=orderRepository.save(order);
		cartService.clearCart(cart.getId());
		return savedOrder;
	}
	private Order createOrder(Cart cart) {
		Order order=new Order();
		order.setUser(cart.getUser());
		order.setOrderStatus(OrderStatus.PENDING);
		order.setOrderDate(LocalDate.now());
		return order;
	}
	private List<OrderItem> createOrderItems(Order order, Cart cart){
		return cart.getItems().stream().map(cartItem -> {
			Product product =cartItem.getProduct();
			product.setInventory(product.getInventory() - cartItem.getQuantity());
			productRepository.save(product);
			return new OrderItem( order, product, cartItem.getQuantity(), cartItem.getUnitPrice());
		}).toList();
	}
	private BigDecimal calculateTotalAmount(List<OrderItem> orderItemList) {
		return orderItemList.stream().map(item -> item.getPrice().multiply(new BigDecimal(item.getQuantity()))).reduce(BigDecimal.ZERO,BigDecimal:: add);
	}
	@Override
	public OrderDTO getOrder(Long orderId) {
		return orderRepository.findById(orderId).map(this :: convertToDto).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
	}
	@Override
	public List<OrderDTO> getUserOrders(Long userId){
		List<Order> orders=orderRepository.findByIdUserId(userId);
		return orders.stream().map(this :: convertToDto).toList();
	}
	private OrderDTO convertToDto(Order order) {
		return modelMapper.map(order, OrderDto.class);
	}
}
