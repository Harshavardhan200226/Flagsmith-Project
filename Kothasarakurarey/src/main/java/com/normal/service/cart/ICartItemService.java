package com.normal.service.cart;

import com.normal.model.CartItem;

public interface ICartItemService {
	void addItemCart(Long cartId, Long productId, int quantity);
	void removeItemFromCart(Long cartId, Long productId);
	void updateItemQuantity(Long cartId, Long productId, int quantity);
	CartItem getCart(Long cartId, Long productId);
}
