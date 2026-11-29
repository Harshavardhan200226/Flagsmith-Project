package com.normal.service.cart;

import org.springframework.stereotype.Service;

import com.normal.model.Cart;
import com.normal.model.CartItem;
import com.normal.model.Product;
import com.normal.repository.CartItemRepository;
import com.normal.repository.CartRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartItemService implements ICartItemService{
	private final CartItemRepository cartItenRepository;
	private final CartRepository cartRepository;
	private final IProducService productService;
	private final ICartService cartService;
	@Override
	public void addItemToCart(Long cartId, Long productId, int quantity) {
		//1.Get the cart
		//2.Get the product
		//3.Check if the product already in the cart
		//4.Id yes, then increase the quantity with the requested quantity
		//5.Id no, then initiate a new CartItem entry.
		Cart cart=cartService.getCart(cartId);
		Product product=productService.getProductById(productId);
		CartItem cartItem=cart.getItems().stream()
										.filter(item -> item.getProduct().getId().equals(productId))
										.findFirst().orElse(new CartItem());
		if(cartItem.getId()==null) {
			cartItem.setCart(cart);
			cartItem.setProduct(product);
			cartItem.setQuantity(quantity);
			cartItem.setUnitPrice(product.getPrice());
		}
		else {
			cartItem.setQuantity(cartItem.getQuantity()+quantity);
		}
		cartItem.setTotalPrice();
		cart.addItem(cartItem);
		cartItemRepository.save(cartItem);
		cartRepository.save(cart);
	}
	@Override
	public void removeItemFromCart(Long cartId, Long productId) {
		Cart cart=cartService.getCart(cartId);
		CartItem itemToRemove=getCartItem(cartId, productId);
		cart.removeItem(itemToRemove);
		cartRepository.save(cart);l
	}
	@Override

}
