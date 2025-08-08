package com.foodorder.foodapp.repository;

import com.foodorder.foodapp.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
