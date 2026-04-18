package com.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dto.ProductDTO;
import com.entity.Category;
import com.entity.Product;
import com.repository.CategoryRepository;
import com.repository.ProductRepository;

import com.service.ProductService;


@Service
public class ProductServiceImpl implements ProductService{
	
	 @Autowired
	 private ProductRepository productRepo;
	 
	 @Autowired
	 private CategoryRepository categoryRepo;
	 
	@Override
	public void addProduct(ProductDTO dto) {
		Category category = categoryRepo.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setCategory(category);
        product.setActive(true);

        productRepo.save(product);
	}

	@Override
	public void updateProduct(Long id, ProductDTO dto) {
		Product product = productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());

        productRepo.save(product);
	}

	@Override
	public void deleteProduct(Long id) {
	        productRepo.deleteById(id);
		
	}

	@Override
	public void toggleProduct(Long id, boolean active) {

	        Product product = productRepo.findById(id)
	                .orElseThrow(() -> new RuntimeException("Product not found"));

	        product.setActive(active);
	        productRepo.save(product);
	}

	@Override
	public void assignCategory(Long productId, Long categoryId) {
		Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Category category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        product.setCategory(category);
        productRepo.save(product);
		
	}

	@Override
	public List<Product> getAllProducts() {
		return productRepo.findAll();
	}

	@Override
	public List<Product> getProductsByCategory(Long categoryId) {
		return productRepo.findByCategoryId(categoryId);
	}

}
