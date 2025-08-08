package com.foodorder.foodapp.service.impl;

import com.foodorder.foodapp.model.*;
import com.foodorder.foodapp.repository.CartRepository;
import com.foodorder.foodapp.repository.UserRepository;
import com.foodorder.foodapp.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Cart getCartByUserId(Long userId) {
        return cartRepository.findByUserId(userId);
    }

    @Override
    public Cart addProductToCart(Long userId, Product product, int quantity) {
        Cart cart = cartRepository.findByUserId(userId);

        // 🔹 Si le panier n'existe pas encore, on le crée
        if (cart == null) {
            cart = new Cart();
            cart.setUser(userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé")));
            cart.setItems(new ArrayList<>());
            cart.setTotalPrice(BigDecimal.ZERO);
        }

        // 🔹 Vérifier si le produit est déjà dans le panier
        CartItem existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(product.getId()))
                .findFirst()
                .orElse(null);

        if (existingItem != null) {
            // Si le produit existe déjà → mise à jour de la quantité et du prix total
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
            existingItem.setTotalPrice(product.getPrice()
                    .multiply(BigDecimal.valueOf(existingItem.getQuantity())));
        } else {
            // Sinon → ajout d’un nouvel article au panier
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            newItem.setTotalPrice(product.getPrice()
                    .multiply(BigDecimal.valueOf(quantity)));
            cart.getItems().add(newItem);
        }

        // 🔹 Recalculer le prix total du panier
        recalculateCartTotal(cart);

        return cartRepository.save(cart);
    }

    @Override
    public Cart removeProductFromCart(Long userId, Long productId) {
        Cart cart = cartRepository.findByUserId(userId);
        if (cart == null) {
            throw new RuntimeException("Panier non trouvé pour l'utilisateur ID " + userId);
        }

        cart.getItems().removeIf(item -> item.getProduct().getId().equals(productId));

        // Recalcul du total après suppression
        recalculateCartTotal(cart);

        return cartRepository.save(cart);
    }

    @Override
    public Cart clearCart(Long userId) {
        Cart cart = cartRepository.findByUserId(userId);
        if (cart == null) {
            throw new RuntimeException("Panier non trouvé pour l'utilisateur ID " + userId);
        }

        cart.getItems().clear();
        cart.setTotalPrice(BigDecimal.ZERO);

        return cartRepository.save(cart);
    }

    @Override
    public Cart updateProductQuantity(Long userId, Long productId, int quantity) {
        Cart cart = cartRepository.findByUserId(userId);
        if (cart == null) {
            throw new RuntimeException("Panier non trouvé pour l'utilisateur ID " + userId);
        }

        cart.getItems().forEach(item -> {
            if (item.getProduct().getId().equals(productId)) {
                item.setQuantity(quantity);
                item.setTotalPrice(item.getProduct().getPrice()
                        .multiply(BigDecimal.valueOf(quantity)));
            }
        });

        // Recalcul du total après modification
        recalculateCartTotal(cart);

        return cartRepository.save(cart);
    }

    @Override
    public List<CartItem> getCartItems(Long userId) {
        Cart cart = cartRepository.findByUserId(userId);
        return (cart != null) ? cart.getItems() : new ArrayList<>();
    }

    // 🔹 Méthode privée pour recalculer le total du panier
    private void recalculateCartTotal(Cart cart) {
        BigDecimal total = cart.getItems().stream()
                .map(CartItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        cart.setTotalPrice(total);
    }
    @Override
    public Cart saveCart(Cart cart) {
        return cartRepository.save(cart); // ✅ Sauvegarde le panier
    }
}
