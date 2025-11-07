package com.ezbuy.com.ezbuy.service;

import com.ezbuy.com.ezbuy.models.Category;
import com.ezbuy.com.ezbuy.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CategoryServiceImpl implements CategoryService{

    @Autowired
    CategoryRepository categoryRepository;

    @Override
    public String createCategory(Category category) {
        return "";
    }

    @Override
    public List<Category> getAllCategory(Integer pageNumber, Integer pageSize) {
        return List.of();
    }

    @Override
    public Category findCategory(Long categoryId) {
        return null;
    }

    @Override
    public String updateCategory(Long categoryId, Category category) {
        return "";
    }

    @Override
    public String deleteCategory(Long categoryId) {
        return "";
    }
}
