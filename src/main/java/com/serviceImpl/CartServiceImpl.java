package com.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dto.CartRequestDTO;
import com.entity.Cart;
import com.entity.CartItem;
import com.entity.Product;
import com.entity.User;
import com.repository.CartItemRepository;
import com.repository.CartRepository;
import com.repository.ProductRepository;
import com.repository.UserRepository;
import com.service.CartService;

@Service
public class CartServiceImpl implements CartService{

	@Autowired private CartRepository cartRepo;
    @Autowired private CartItemRepository cartItemRepo;
    @Autowired private ProductRepository productRepo;
    @Autowired private UserRepository userRepo; // ✅ added

    @Override
    public void addToCart(CartRequestDTO dto) {

        Cart cart = cartRepo.findByUserId(dto.getUserId())
                .orElseGet(() -> {

                    // ✅ FIX: fetch user from DB instead of new User(id)
                    User user = userRepo.findById(dto.getUserId())
                            .orElseThrow(() -> new RuntimeException("User not found"));

                    Cart newCart = new Cart();
                    newCart.setUser(user);

                    return cartRepo.save(newCart);
                });

        Product product = productRepo.findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        CartItem item = cartItemRepo
                .findByCartIdAndProductId(cart.getId(), product.getId())
                .orElse(new CartItem());

        item.setCart(cart);
        item.setProduct(product);
        item.setQuantity(item.getQuantity() + dto.getQuantity());

        cartItemRepo.save(item);
    }

    @Override
    public void updateCart(CartRequestDTO dto) {

        Cart cart = cartRepo.findByUserId(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        CartItem item = cartItemRepo
                .findByCartIdAndProductId(cart.getId(), dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Item not found"));

        item.setQuantity(dto.getQuantity());
        cartItemRepo.save(item);
    }

    @Override
    public void removeItem(Long productId) {

        // ⚠️ This assumes productId == cartItemId (keeping your design unchanged)
        CartItem item = cartItemRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        cartItemRepo.delete(item);
    }

    @Override
    public Cart getCart(Long userId) {

        return cartRepo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
    }
}
