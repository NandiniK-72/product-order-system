package com.service;

import java.util.List;

import com.entity.Order;

public interface OrderService {
	Order placeOrder(Long userId);

    List<Order> getUserOrders(Long userId);

    List<Order> getAllOrders();
}
