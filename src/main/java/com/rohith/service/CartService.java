package com.rohith.service;

import java.util.List;

import com.rohith.controller.ProductNotFound;
import com.rohith.exception.CartItemNotFound;
import com.rohith.models.Cart;
import com.rohith.models.CartDTO;
import com.rohith.models.CartItem;




public interface CartService {

	public Cart addProductToCart(CartDTO cart, String token) throws CartItemNotFound;
	public Cart getCartProduct(String token);
	public Cart removeProductFromCart(CartDTO cartDto,String token) throws ProductNotFound;
//	public Cart changeQuantity(Product product,Customer customer,Integer quantity);

	public Cart clearCart(String token);

}
