package com.ezbuy.com.ezbuy.controllers;

import com.ezbuy.com.ezbuy.models.Product;
import com.ezbuy.com.ezbuy.payLoads.CategoryDTO;
import com.ezbuy.com.ezbuy.payLoads.ProductDTO;
import com.ezbuy.com.ezbuy.payLoads.ProductResponse;
import com.ezbuy.com.ezbuy.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping("/public/products")
    public ResponseEntity<ProductResponse> GetAllProducts(
            @RequestParam (name = "pageNumber",defaultValue = "0",required = false) Integer pageNumber,
            @RequestParam (name="pageSize",defaultValue = "50",required = false) Integer pageSize
    ){
        ProductResponse products=productService.getAllProducts(pageNumber,pageSize);

        return new ResponseEntity<>(products, HttpStatus.OK);
    }
    @GetMapping("/category/{categoryId}/product")
    public ResponseEntity<ProductResponse> GetProductByCategory(
            @PathVariable Long categoryId,
            @RequestParam (name = "pageNumber",defaultValue = "0",required = false) Integer pageNumber,
            @RequestParam (name="pageSize",defaultValue = "50",required = false) Integer pageSize
    ){
        ProductResponse productResponse=productService.getProductsByCategory(categoryId,pageNumber,pageSize);
        return new ResponseEntity<>(productResponse,HttpStatus.OK);
    }

    @GetMapping("/public/product/keyword/{keyword}")
    public ResponseEntity<ProductResponse> GetProductByKeyword(
            @PathVariable String keyword,
            @RequestParam (name = "pageNumber",defaultValue = "0",required = false) Integer pageNumber,
            @RequestParam (name="pageSize",defaultValue = "50",required = false) Integer pageSize
    ){
        ProductResponse productResponse=productService.getProductsByKeyword(keyword,pageNumber,pageSize);
        return new ResponseEntity<>(productResponse,HttpStatus.OK);
    }

    @PutMapping("/admin/edit/product/{productId}")
    public ResponseEntity<ProductDTO> Update(
            @PathVariable Long productId,
            @RequestBody Product product
    ){
        ProductDTO updatedProductDTO = productService.updateProduct(productId,product);
        return new ResponseEntity(updatedProductDTO, HttpStatus.OK);
    }

    @DeleteMapping("/admin/delete/product/{productId}")
    public ResponseEntity<ProductDTO> Delete(
            @PathVariable Long productId
    ){
        ProductDTO deletedProduct = productService.deleteProduct(productId);
        return new ResponseEntity<>(deletedProduct,HttpStatus.OK);
    }
}
