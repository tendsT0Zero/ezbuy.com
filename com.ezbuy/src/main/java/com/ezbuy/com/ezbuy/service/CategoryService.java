package com.ezbuy.com.ezbuy.service;

import com.ezbuy.com.ezbuy.models.Category;

import java.util.List;

public interface CategoryService {
    public String createCategory(Category category);
    public List<Category> getAllCategory(Integer pageNumber,Integer pageSize);
    public Category findCategory(Long categoryId);
    public String updateCategory(Long categoryId,Category category);
    public String deleteCategory(Long categoryId);
}
