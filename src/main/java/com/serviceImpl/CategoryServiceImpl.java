package com.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Category;
import com.repository.CategoryRepository;
import com.service.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService{

	 @Autowired private CategoryRepository categoryRepo;

	@Override
	public void addCategory(Category category) {
		categoryRepo.save(category);
		
	}

	@Override
	public void updateCategory(Long id, Category category) {
		Category existing = categoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        existing.setName(category.getName());
        categoryRepo.save(existing);
	}

	@Override
	public void deleteCategory(Long id) {
		 categoryRepo.deleteById(id);
	}

	@Override
	public List<Category> getAllCategories() {
		return categoryRepo.findAll();
	}

}
