package com.ezbuy.com.ezbuy.service;

import com.ezbuy.com.ezbuy.exceptions.ResourceNotFoundException;
import com.ezbuy.com.ezbuy.models.Category;
import com.ezbuy.com.ezbuy.models.Product;
import com.ezbuy.com.ezbuy.payLoads.ProductDTO;
import com.ezbuy.com.ezbuy.payLoads.ProductResponse;
import com.ezbuy.com.ezbuy.repositories.CategoryRepository;
import com.ezbuy.com.ezbuy.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.Mapping;

import java.util.List;
import java.util.stream.Collectors;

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

    @Override
    public ProductResponse getAllProducts(Integer pageNumber, Integer pageSize) {
        Pageable pageDetails = PageRequest.of(pageNumber,pageSize);
        Page<Product> productPage =productRepository.findAll(pageDetails);
        List<Product> productList=productPage.getContent();
        List<ProductDTO> productDTOS=productList.stream().map(product ->
            new ProductDTO(
                    product.getProductId(),
                    product.getProductName(),
                    product.getImage(),
                    product.getQuantity(),
                    product.getPrice(),
                    product.getDiscount(),
                    product.getSpecialPrice()
            )
        ).collect(Collectors.toList());

        ProductResponse productResponse=new ProductResponse();
        productResponse.setProductDTOS(productDTOS);
        return productResponse;
    }

    @Override
    public ProductResponse getProductsByCategory(Long categoryId, Integer pageNumber, Integer pageSize) {
        Category category =categoryRepository.findById(categoryId).orElseThrow(
                ()->new ResourceNotFoundException("Category","CategoryId",categoryId)
        );

        Pageable pageDetails =PageRequest.of(pageNumber,pageSize);
        Page<Product> productPage=productRepository.findProductByCategory(pageDetails,category);
        List<Product> productList=productPage.getContent();

        List<ProductDTO> productDTOS=productList.stream().map(product ->
                    new ProductDTO(
                            product.getProductId(),
                            product.getProductName(),
                            product.getImage(),
                            product.getQuantity(),
                            product.getPrice(),
                            product.getDiscount(),
                            product.getSpecialPrice()
                    )
                ).collect(Collectors.toList());
        ProductResponse productResponse=new ProductResponse(productDTOS);

        return productResponse;
    }

    @Override
    public ProductResponse getProductsByKeyword(String keyword, Integer pageNumber, Integer pageSize) {

        Pageable pageDetails =PageRequest.of(pageNumber,pageSize);
        Page<Product> productPage=productRepository.findByProductNameLikeIgnoreCase("%"+keyword+"%",pageDetails);
        List<Product> productList=productPage.getContent();

        List<ProductDTO> productDTOS=productList.stream().map(product ->
                new ProductDTO(
                        product.getProductId(),
                        product.getProductName(),
                        product.getImage(),
                        product.getQuantity(),
                        product.getPrice(),
                        product.getDiscount(),
                        product.getSpecialPrice()
                )
        ).collect(Collectors.toList());
        ProductResponse productResponse=new ProductResponse(productDTOS);

        return productResponse;
    }

    @Override
    public ProductDTO updateProduct(Long productId, Product product) {
        Product existingProduct = productRepository.findById(productId).orElseThrow(
                ()->new ResourceNotFoundException("Product","productId",productId)
        );

        existingProduct.setProductName(product.getProductName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setDiscount(product.getDiscount());
        existingProduct.setImage(product.getImage());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setQuantity(product.getQuantity());


        productRepository.save(existingProduct);
        ProductDTO updatedProduct= new ProductDTO(
                existingProduct.getProductId(),
                existingProduct.getProductName(),
                existingProduct.getImage(),
                existingProduct.getQuantity(),
                existingProduct.getPrice(),
                existingProduct.getDiscount(),
                existingProduct.getSpecialPrice()
        );

        return updatedProduct;
    }

    @Override
    public ProductDTO deleteProduct(Long productId) {
        Product existingProduct = productRepository.findById(productId).orElseThrow(
                ()->new ResourceNotFoundException("Product","productId",productId)
        );
        productRepository.delete(existingProduct);
        ProductDTO deletedProduct= new ProductDTO(
                existingProduct.getProductId(),
                existingProduct.getProductName(),
                existingProduct.getImage(),
                existingProduct.getQuantity(),
                existingProduct.getPrice(),
                existingProduct.getDiscount(),
                existingProduct.getSpecialPrice()
        );
        return deletedProduct;
    }
}
