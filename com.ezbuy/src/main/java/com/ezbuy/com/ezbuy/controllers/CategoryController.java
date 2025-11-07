package com.ezbuy.com.ezbuy.controllers;

import com.ezbuy.com.ezbuy.models.Category;
import com.ezbuy.com.ezbuy.payLoads.CategoryDTO;
import com.ezbuy.com.ezbuy.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class CategoryController {
    @Autowired
    CategoryService categoryService;

    @PostMapping("api/admin/category/create")
    public String Create(@Valid @RequestBody Category category){
        return categoryService.createCategory(category);
    }
    @GetMapping("api/public/category/find/{categoryId}")
    public CategoryDTO find(@PathVariable Long categoryId){
        Category category= categoryService.findCategory(categoryId);
        return new CategoryDTO(category.getCategoryId(),category.getCategoryName());
    }
}
