package com.ezbuy.com.ezbuy.service;

import com.ezbuy.com.ezbuy.models.Category;
import com.ezbuy.com.ezbuy.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.awt.print.Pageable;
import java.util.List;
@Service
public class CategoryServiceImpl implements CategoryService{

    @Autowired
    CategoryRepository categoryRepository;

    @Override
    public String createCategory(Category category) {
        categoryRepository.save(category);
        return "Category Added Successfully";
    }

    @Override
    public List<Category> getAllCategory(Integer pageNumber, Integer pageSize) {
        Pageable pageDetails= (Pageable) PageRequest.of(pageNumber,pageSize);
        Page<Category> categoryPage=categoryRepository.findAll((org.springframework.data.domain.Pageable) pageDetails);

        List<Category> categories=categoryPage.getContent();
        return categories;
    }

    @Override
    public Category findCategory(Long categoryId) {
        Category category =categoryRepository.findById(categoryId).orElseThrow(()-> new RuntimeException("Category with Id : "+categoryId+" not found"));
        return category;
    }

    @Override
    public String updateCategory(Long categoryId, Category category) {
        Category existingCategory=categoryRepository.getReferenceById(categoryId);
        if(existingCategory!=null){
            existingCategory.setCategoryName(category.getCategoryName());
            categoryRepository.save(existingCategory);
            return "Succesfully Updated.";
        }
        else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Category with provided id does not exist.");
        }
    }

    @Override
    public String deleteCategory(Long categoryId) {
        Category existingCategory=categoryRepository.getReferenceById(categoryId);
        if(existingCategory==null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Category Does not exist.");
        }
        categoryRepository.delete(existingCategory);
        return "Category deleted successfully";
    }
}
