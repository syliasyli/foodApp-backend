package com.foodorder.foodapp.service;

import com.foodorder.foodapp.model.Order;
import java.util.List;

public interface OrderService {

    /**
     * Créer une commande à partir du panier d’un utilisateur
     */
    Order placeOrderFromCart(Long userId);

    /**
     * Récupérer une commande par son ID
     */
    Order getOrderById(Long id);

    /**
     * Récupérer toutes les commandes d’un utilisateur
     */
    List<Order> getOrdersByUser(Long userId);

    /**
     * Récupérer toutes les commandes (admin)
     */
    List<Order> getAllOrders();

    /**
     * Mettre à jour le statut d'une commande
     */
    Order updateOrderStatus(Long id, String status);

    /**
     * Annuler une commande
     */
    void cancelOrder(Long id);
}
