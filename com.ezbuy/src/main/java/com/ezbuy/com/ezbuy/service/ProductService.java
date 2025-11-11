package com.ezbuy.com.ezbuy.service;

import com.ezbuy.com.ezbuy.models.Product;
import com.ezbuy.com.ezbuy.payLoads.ProductDTO;
import com.ezbuy.com.ezbuy.payLoads.ProductResponse;

public interface ProductService {
    ProductDTO addProduct(Long categoryId, Product product);

    ProductResponse getAllProducts(Integer pageNumber, Integer pageSize);

    ProductResponse getProductsByCategory(Long categoryId, Integer pageNumber, Integer pageSize);

    ProductResponse getProductsByKeyword(String keyword, Integer pageNumber, Integer pageSize);
}
