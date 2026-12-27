package com.rohith.service;

import com.rohith.models.CartDTO;
import com.rohith.models.CartItem;

public interface CartItemService {

	public CartItem createItemforCart(CartDTO cartdto);

}
