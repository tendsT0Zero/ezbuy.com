package com.ezbuy.com.ezbuy.repositories;

import com.ezbuy.com.ezbuy.models.Category;
import com.ezbuy.com.ezbuy.models.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
    Page<Product> findProductByCategory(Pageable pageDetails, Category category);

    Page<Product> findByProductNameLikeIgnoreCase(String s,Pageable pageDetails);
}
