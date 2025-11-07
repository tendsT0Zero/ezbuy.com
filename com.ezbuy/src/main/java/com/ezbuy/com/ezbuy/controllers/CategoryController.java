package com.ezbuy.com.ezbuy.controllers;

import com.ezbuy.com.ezbuy.models.Category;
import com.ezbuy.com.ezbuy.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CategoryController {
    @Autowired
    CategoryService categoryService;

    @PostMapping("api/admin/category/create")
    public String Create(@Valid @RequestBody Category category){
        return categoryService.createCategory(category);
    }
}
