package com.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Cart;
import com.entity.CartItem;
import com.entity.Inventory;
import com.entity.Order;
import com.entity.OrderItem;
import com.repository.CartRepository;
import com.repository.InventoryRepository;
import com.repository.OrderRepository;
import com.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService{

	@Autowired private CartRepository cartRepo;
    @Autowired private InventoryRepository inventoryRepo;
    @Autowired private OrderRepository orderRepo; 
    
	@Override
	public Order placeOrder(Long userId) {
		 Cart cart = cartRepo.findByUserId(userId)
	                .orElseThrow(() -> new RuntimeException("Cart not found"));

	        if (cart.getItems().isEmpty()) {
	            throw new RuntimeException("Cart is empty");
	        }
	        Order order = new Order();
	        order.setUser(cart.getUser());
	        order.setStatus("PLACED");

	        List<OrderItem> orderItems = new ArrayList<>();
	        double total = 0;

	        for (CartItem item : cart.getItems()) {

	            Inventory inventory = inventoryRepo.findByProductId(item.getProduct().getId())
	                    .orElseThrow(() -> new RuntimeException("Inventory not found"));

	            if (inventory.getQuantity() < item.getQuantity()) {
	                throw new RuntimeException("Insufficient inventory for product: "
	                        + item.getProduct().getName());
	            }

	            inventory.setQuantity(inventory.getQuantity() - item.getQuantity());
	            inventoryRepo.save(inventory);

	            OrderItem orderItem = new OrderItem();
	            orderItem.setOrder(order);
	            orderItem.setProduct(item.getProduct());
	            orderItem.setQuantity(item.getQuantity());
	            orderItem.setPrice(item.getProduct().getPrice());

	            total += item.getQuantity() * item.getProduct().getPrice();
	            orderItems.add(orderItem);
	        }

	        order.setItems(orderItems);
	        order.setTotalAmount(total);

	        Order saved = orderRepo.save(order);

	        // clear cart
	        cart.getItems().clear();
	        cartRepo.save(cart);

	        return saved;
	}

	@Override
	public List<Order> getUserOrders(Long userId) {
		return orderRepo.findByUserId(userId);
	}

	@Override
	public List<Order> getAllOrders() {
		return orderRepo.findAll();
	}

}
