package com.ezbuy.com.ezbuy.repositories;

import com.ezbuy.com.ezbuy.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
