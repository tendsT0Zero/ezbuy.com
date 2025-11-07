package com.ezbuy.com.ezbuy.repositories;

import com.ezbuy.com.ezbuy.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {
}
