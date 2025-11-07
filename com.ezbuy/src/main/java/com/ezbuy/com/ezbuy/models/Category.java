package com.ezbuy.com.ezbuy.models;

import jakarta.persistence.Entity;

@Entity(name="categories")
public class Category {
    private Long categoryId;
    private String categoryName;
}
