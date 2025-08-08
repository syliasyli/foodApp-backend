package com.foodorder.foodapp.service.impl;

import com.foodorder.foodapp.model.Cart;
import com.foodorder.foodapp.model.CartItem;
import com.foodorder.foodapp.model.Order;
import com.foodorder.foodapp.model.OrderItem;
import com.foodorder.foodapp.repository.OrderRepository;
import com.foodorder.foodapp.service.CartService;
import com.foodorder.foodapp.service.OrderService;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CartService cartService;
//    @Transactional
    @Override
  
    public Order placeOrderFromCart(Long userId) {
        // 1️⃣ Récupérer le panier
        Cart cart = cartService.getCartByUserId(userId);
        if (cart == null || cart.getItems().isEmpty()) {
            throw new RuntimeException("Le panier est vide !");
        }

        // 2️⃣ Créer la commande
        Order order = new Order();
        order.setUser(cart.getUser());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PENDING");
        order.setTotalAmount(cart.getTotalPrice());

        // Important : initialiser la liste pour éviter les null
        List<OrderItem> orderItems = new ArrayList<>();

        // 3️⃣ Convertir chaque CartItem en OrderItem
        for (CartItem cartItem : cart.getItems()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order); // côté propriétaire de la relation
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setTotalPrice(
                cartItem.getProduct().getPrice()
                        .multiply(BigDecimal.valueOf(cartItem.getQuantity()))
            );

            orderItems.add(orderItem);
        }

        //  Lier la liste d’items à la commande
        order.setItems(orderItems); //  côté inverse

        //  Sauvegarder la commande et ses items (cascade = ALL)
        Order savedOrder = orderRepository.save(order);

        //  Vider le panier après création de la commande
        cartService.clearCart(userId);

        // Retourner la commande créée
        return savedOrder;
    }


    @Override
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande introuvable avec ID : " + id));
    }

    @Override
    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order updateOrderStatus(Long id, String status) {
        Order order = getOrderById(id);
        order.setStatus(status);
        return orderRepository.save(order);
    }

    @Override
    public void cancelOrder(Long id) {
        Order order = getOrderById(id);
        order.setStatus("CANCELLED");
        orderRepository.save(order);
    }
}
