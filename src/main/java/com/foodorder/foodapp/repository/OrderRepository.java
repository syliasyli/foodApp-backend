package com.foodorder.foodapp.repository;

import com.foodorder.foodapp.model.Order;
import com.foodorder.foodapp.model.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
    List<Order> findByUser(User user);
}
