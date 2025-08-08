package com.foodorder.foodapp.controller;

import com.foodorder.foodapp.model.Cart;
import com.foodorder.foodapp.model.CartItem;
import com.foodorder.foodapp.model.Product;
import com.foodorder.foodapp.model.User;
import com.foodorder.foodapp.service.CartService;
import com.foodorder.foodapp.service.ProductService;
import com.foodorder.foodapp.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/cart")
public class CartController {
	@Autowired
    private  CartService cartService;
	@Autowired
    private ProductService productService;
	@Autowired
    private  UserService userService;

    // ✅ Ajouter un produit au panier
    @PostMapping("/add")
    public ResponseEntity<Cart> addProductToCart(@RequestBody CartItem cartItem) {
        Long userId = cartItem.getCart().getUser().getId();
        Long productId = cartItem.getProduct().getId();
        int quantity = cartItem.getQuantity();

        Product product = productService.getProductById(productId);
        User user = userService.getUserById(userId);

        Cart updatedCart = cartService.addProductToCart(user.getId(), product, quantity);
        return ResponseEntity.ok(updatedCart);
    }

    // ✅ Supprimer un produit du panier
    @PostMapping("/remove")
    public ResponseEntity<Cart> removeProductFromCart(@RequestBody CartItem cartItem) {
        Long userId = cartItem.getCart().getUser().getId();
        Long productId = cartItem.getProduct().getId();

        Product product = productService.getProductById(productId);
        Cart updatedCart = cartService.removeProductFromCart(userId, product.getId());

        return ResponseEntity.ok(updatedCart);
    }

    // ✅ Vider complètement le panier
   
    @PostMapping("/clear")
    public ResponseEntity<Void> clearCart(@RequestBody Map<String, Long> request) {
        Long userId = request.get("userId");
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
    // ✅ Obtenir le panier de l'utilisateur
    @PostMapping("/get")
    public ResponseEntity<Cart> getCartByUser(@RequestBody User user) {
        Long userId = user.getId();
        Cart cart = cartService.getCartByUserId(userId);
        return ResponseEntity.ok(cart);
    }
}
