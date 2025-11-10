package com.ezbuy.com.ezbuy.service;

import com.ezbuy.com.ezbuy.models.Product;
import com.ezbuy.com.ezbuy.payLoads.ProductDTO;

public interface ProductService {
    ProductDTO addProduct(Long categoryId, Product product);
}
