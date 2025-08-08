package com.foodorder.foodapp.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.foodorder.foodapp.model.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Cart findByUserId(Long userId); // utile pour retrouver le panier de l'utilisateur
}
