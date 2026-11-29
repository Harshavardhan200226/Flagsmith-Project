package com.normal.service.cart;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.normal.model.Cart;
import com.normal.repository.CartItemRepository;
import com.normal.repository.CartRepository;

@Service
public class CartService implements ICartService{
	private final CartRepository cartRepository;
	private final CartItemRepository cartItemRepository;
	private final AtomicLong cartIdGenerator=new AtomicLong(0);
	@Override
	public Cart getCart(Long id) {
		Cart cart=cartRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cart not found"));
		BigDecimal totalAmount=cart.getTotalAmount();
		cart.setTotalAmount(totalAmount);
		return cartRepository.save(cart);	
		}
	@Override
	public BigDecimal  getTotalPrice(Long id) {
		Cart cart=getCart(id);
		return cart.getTotalAmount();
	}
	@Override
	public Long initializeNewCart() {
		Cart cart=new Cart();
		Long newCartId=cartIdGenerator.incrementAndGet();
		newCart.setId(newCartId);
		return cartRepository.save(newCart).getId();
	}
	@Override
	public Cart getCartByUserId(Long userId) {
		return cartRepository.findByUserId(userId);
	}
}
