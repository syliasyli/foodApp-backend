package com.foodorder.foodapp.repository;

import com.foodorder.foodapp.model.Category;
import com.foodorder.foodapp.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategory(Category category);
}
