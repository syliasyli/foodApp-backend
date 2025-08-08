package com.foodorder.foodapp.service;

import com.foodorder.foodapp.model.OrderItem;

import java.util.List;

public interface OrderItemService {
    OrderItem createOrderItem(OrderItem orderItem);         // Créer un article de commande
    OrderItem getOrderItemById(Long id);                     // Trouver par ID
    List<OrderItem> getItemsByOrderId(Long orderId);         // Tous les items pour une commande
    void deleteOrderItem(Long id);                           // Supprimer un article
}
