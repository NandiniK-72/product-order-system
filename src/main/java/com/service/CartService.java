package com.service;

import com.dto.CartRequestDTO;
import com.entity.Cart;

public interface CartService {

	void addToCart(CartRequestDTO dto);

    void updateCart(CartRequestDTO dto);

    void removeItem(Long productId);

    Cart getCart(Long userId);
}
