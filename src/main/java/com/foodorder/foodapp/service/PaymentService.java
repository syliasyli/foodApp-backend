package com.foodorder.foodapp.service;

import com.foodorder.foodapp.model.Order;
import com.foodorder.foodapp.model.Payment;

import java.util.List;

public interface PaymentService {
    Payment createPayment(Order order, String method, Double amount);
    Payment updateStatus(Long paymentId, boolean successful);
    Payment getPaymentById(Long id);
    List<Payment> getAllPayments();
}
