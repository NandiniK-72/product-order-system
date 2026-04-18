package com.service;

import java.util.List;

import com.dto.ProductDTO;
import com.entity.Product;

public interface ProductService {

	void addProduct(ProductDTO dto);

    void updateProduct(Long id, ProductDTO dto);

    void deleteProduct(Long id);

    void toggleProduct(Long id, boolean active);

    void assignCategory(Long productId, Long categoryId);

    List<Product> getAllProducts();

    List<Product> getProductsByCategory(Long categoryId);
}
