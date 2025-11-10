package com.ezbuy.com.ezbuy.controllers;

import com.ezbuy.com.ezbuy.models.Category;
import com.ezbuy.com.ezbuy.payLoads.CategoryDTO;
import com.ezbuy.com.ezbuy.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    @GetMapping("api/public/cartegory/categories")
    public List<CategoryDTO> GetAllCategories(
            @RequestParam(name="pageNumber",required = false,defaultValue = "0") Integer pageNumber,
            @RequestParam(name="pageSize",required = false,defaultValue = "50") Integer pageSize
    ){
        List<Category> categories= categoryService.getAllCategory(pageNumber,pageSize);
        return categories.stream()
                .map(category->new CategoryDTO(category.getCategoryId(),category.getCategoryName()))
                .toList();

    }

    @PostMapping("/api/admin/category/delete/{categoryId}")
    public String Delete(@PathVariable Long categoryId){
        return categoryService.deleteCategory(categoryId);
    }

    @PostMapping("api/admin/category/update/{categoryId}")
    public String Update(@PathVariable Long categoryId,@Valid @RequestBody Category category){
        return categoryService.updateCategory(categoryId,category);
    }
}
