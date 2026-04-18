package com.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Inventory;
import com.entity.Product;
import com.repository.InventoryRepository;
import com.repository.ProductRepository;
import com.service.InventoryService;

@Service
public class InventoryServiceImpl implements InventoryService{

	@Autowired private InventoryRepository inventoryRepo;
    @Autowired private ProductRepository productRepo;
    
	@Override
	public void updateInventory(Long productId, int quantity) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Inventory inventory = inventoryRepo.findByProductId(productId)
                .orElse(new Inventory());

        inventory.setProduct(product);
        inventory.setQuantity(quantity);

        inventoryRepo.save(inventory);
	}

}
