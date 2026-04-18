package com.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dto.ProductDTO;
import com.service.InventoryService;
import com.service.ProductService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private ProductService productService;

    @Autowired
    private InventoryService inventoryService;

    // Add product
    @PostMapping("/products")
    public ResponseEntity<String> addProduct(@RequestBody ProductDTO dto) {
        productService.addProduct(dto);
        return ResponseEntity.ok("Product added");
    }

    // Update product
    @PutMapping("/products/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable Long id,
                                                @RequestBody ProductDTO dto) {
        productService.updateProduct(id, dto);
        return ResponseEntity.ok("Product updated");
    }

    // Delete product
    @DeleteMapping("/products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted");
    }

    // Enable / Disable product
    @PutMapping("/products/{id}/status")
    public ResponseEntity<String> toggleProduct(@PathVariable Long id,
                                                @RequestParam boolean active) {
        productService.toggleProduct(id, active);
        return ResponseEntity.ok("Product status updated");
    }

    // Assign category
    @PostMapping("/products/{productId}/category/{categoryId}")
    public ResponseEntity<String> assignCategory(@PathVariable Long productId,
                                                 @PathVariable Long categoryId) {
        productService.assignCategory(productId, categoryId);
        return ResponseEntity.ok("Category assigned");
    }

    // Update inventory
    @PutMapping("/inventory/{productId}")
    public ResponseEntity<String> updateInventory(@PathVariable Long productId,
                                                  @RequestBody Map<String, Integer> request) {
        inventoryService.updateInventory(productId, request.get("quantity"));
        return ResponseEntity.ok("Inventory updated");
    }
}