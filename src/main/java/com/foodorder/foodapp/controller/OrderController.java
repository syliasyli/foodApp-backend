package com.foodorder.foodapp.controller;

import com.foodorder.foodapp.model.Order;
import com.foodorder.foodapp.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Indique que c'est un contrôleur REST
@RequestMapping("/api/orders") // Préfixe pour toutes les routes
public class OrderController {

    @Autowired
    private OrderService orderService; // Service qui gère la logique métier des commandes

//    Créer une commande à partir du panier
//     * URL : POST http://localhost:8080/api/orders/from-cart/{userId}
 
    @PostMapping("/from-cart/{userId}")
    public Order placeOrderFromCart(@PathVariable Long userId) {
        // Appelle le service pour créer la commande
        return orderService.placeOrderFromCart(userId);
    }

//    Récupérer une commande par ID
//     GET http://localhost:8080/api/orders/{id}
    
    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

// Récupérer toutes les commandes d’un utilisateur
//   GET http://localhost:8080/api/orders/user/{userId}
   
    @GetMapping("/user/{userId}")
    public List<Order> getOrdersByUser(@PathVariable Long userId) {
        return orderService.getOrdersByUser(userId);
    }

//    Récupérer toutes les commandes (admin)
//      URL : GET http://localhost:8080/api/orders
     
    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

   
//     Mettre à jour le statut d’une commande
//    URL : PUT http://localhost:8080/api/orders/{id}/status?status=DELIVERED
  
    @PutMapping("/{id}/status")
    public Order updateOrderStatus(@PathVariable Long id, @RequestParam String status) {
        return orderService.updateOrderStatus(id, status);
    }

//     Annuler une commande
//      URL : DELETE http://localhost:8080/api/orders/{id}/cancel
    
    @DeleteMapping("/{id}/cancel")
    public String cancelOrder(@PathVariable Long id) {
        orderService.cancelOrder(id);
        return "Commande annulée avec succès !";
    }
}
