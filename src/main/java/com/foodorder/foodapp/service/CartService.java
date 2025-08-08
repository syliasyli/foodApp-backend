package com.foodorder.foodapp.service;



import com.foodorder.foodapp.model.Cart;
import com.foodorder.foodapp.model.CartItem;
import com.foodorder.foodapp.model.Product;


import java.util.List;

public interface CartService {

    Cart getCartByUserId(Long userId);

    Cart addProductToCart(Long userId, Product product, int quantity);

    Cart removeProductFromCart(Long userId, Long productId);

    Cart clearCart(Long userId);

    List<CartItem> getCartItems(Long userId);
    
    Cart updateProductQuantity(Long userId, Long productId, int quantity);
   
    Cart saveCart(Cart cart);

}
