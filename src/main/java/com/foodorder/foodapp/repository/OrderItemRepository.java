package com.foodorder.foodapp.repository;

import com.foodorder.foodapp.model.Order;
import com.foodorder.foodapp.model.OrderItem;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
	List<OrderItem> findByOrder(Order order);
}
