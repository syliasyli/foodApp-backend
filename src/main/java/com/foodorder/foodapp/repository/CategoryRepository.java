package com.foodorder.foodapp.repository;

import com.foodorder.foodapp.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
