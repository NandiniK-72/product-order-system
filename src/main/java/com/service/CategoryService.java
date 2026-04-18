package com.service;

import java.util.List;

import com.entity.Category;

public interface CategoryService {

	void addCategory(Category category);

    void updateCategory(Long id, Category category);

    void deleteCategory(Long id);

    List<Category> getAllCategories();
}
