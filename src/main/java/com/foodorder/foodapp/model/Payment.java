package com.foodorder.foodapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String method; // exemple : "card", "cash", "paypal"
    
    private Double amount;

    private LocalDateTime paymentDate;

    private boolean successful;

    @OneToOne
    @JoinColumn(name = "order_id")
    private Order order;

    
    public Payment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Payment(Long id, String method, Double amount, LocalDateTime paymentDate, boolean successful, Order order) {
		super();
		this.id = id;
		this.method = method;
		this.amount = amount;
		this.paymentDate = paymentDate;
		this.successful = successful;
		this.order = order;
	}

	// Getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }

    public boolean isSuccessful() {
        return successful;
    }

    public void setSuccessful(boolean successful) {
        this.successful = successful;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}
