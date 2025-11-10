package com.ezbuy.com.ezbuy.service;

import com.ezbuy.com.ezbuy.exceptions.ResourceNotFoundException;
import com.ezbuy.com.ezbuy.models.Category;
import com.ezbuy.com.ezbuy.models.Product;
import com.ezbuy.com.ezbuy.payLoads.ProductDTO;
import com.ezbuy.com.ezbuy.repositories.CategoryRepository;
import com.ezbuy.com.ezbuy.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.Mapping;

@Service
public class ProductServiceImpl implements ProductService{
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private ProductRepository productRepository;

    @Override
    public ProductDTO addProduct(Long categoryId, Product product) {
        Category category= categoryRepository.findById(categoryId).orElseThrow(
                ()->    new ResourceNotFoundException("Category","CategoryId",categoryId)
        );

        product.setCategory(category);
        double specialPrice=product.getPrice() - (product.getDiscount() * 0.01) * product.getPrice();
        product.setImage("default.png");
        product.setSpecialPrice(specialPrice);

        productRepository.save(product);

        ProductDTO productDTO =new ProductDTO(
                product.getProductId(),
                product.getProductName(),
                product.getImage(),
                product.getQuantity(),
                product.getPrice(),
                product.getDiscount(),
                product.getSpecialPrice()
        );


        return productDTO;
    }
}
