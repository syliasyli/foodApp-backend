package com.foodorder.foodapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class DeliveryInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String deliveryPersonName;

    private String deliveryPersonPhone;

    private LocalDateTime estimatedDeliveryTime;

    private String deliveryInstructions;

    private String deliveryStatus; // Par exemple : "Pending", "Out for Delivery", "Delivered"

    @OneToOne(mappedBy = "deliveryInfo")
    private Order order;

    
    public DeliveryInfo() {
		super();
		// TODO Auto-generated constructor stub
	}

	public DeliveryInfo(Long id, String deliveryPersonName, String deliveryPersonPhone,
			LocalDateTime estimatedDeliveryTime, String deliveryInstructions, String deliveryStatus, Order order) {
		super();
		this.id = id;
		this.deliveryPersonName = deliveryPersonName;
		this.deliveryPersonPhone = deliveryPersonPhone;
		this.estimatedDeliveryTime = estimatedDeliveryTime;
		this.deliveryInstructions = deliveryInstructions;
		this.deliveryStatus = deliveryStatus;
		this.order = order;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDeliveryPersonName() {
		return deliveryPersonName;
	}

	public void setDeliveryPersonName(String deliveryPersonName) {
		this.deliveryPersonName = deliveryPersonName;
	}

	public String getDeliveryPersonPhone() {
		return deliveryPersonPhone;
	}

	public void setDeliveryPersonPhone(String deliveryPersonPhone) {
		this.deliveryPersonPhone = deliveryPersonPhone;
	}

	public LocalDateTime getEstimatedDeliveryTime() {
		return estimatedDeliveryTime;
	}

	public void setEstimatedDeliveryTime(LocalDateTime estimatedDeliveryTime) {
		this.estimatedDeliveryTime = estimatedDeliveryTime;
	}

	public String getDeliveryInstructions() {
		return deliveryInstructions;
	}

	public void setDeliveryInstructions(String deliveryInstructions) {
		this.deliveryInstructions = deliveryInstructions;
	}

	public String getDeliveryStatus() {
		return deliveryStatus;
	}

	public void setDeliveryStatus(String deliveryStatus) {
		this.deliveryStatus = deliveryStatus;
	}

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	// ====== Getters & Setters ======

   }