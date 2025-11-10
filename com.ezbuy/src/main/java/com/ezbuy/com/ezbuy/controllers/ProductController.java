package com.ezbuy.com.ezbuy.controllers;

import com.ezbuy.com.ezbuy.models.Product;
import com.ezbuy.com.ezbuy.payLoads.CategoryDTO;
import com.ezbuy.com.ezbuy.payLoads.ProductDTO;
import com.ezbuy.com.ezbuy.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping("/admin/category/{categoryId}/product")
    public ResponseEntity<ProductDTO> Create(@RequestBody Product product, @PathVariable Long categoryId){
        ProductDTO productDTO = productService.addProduct(categoryId,product);
        return new ResponseEntity<>(productDTO, HttpStatus.CREATED);
    }
}
