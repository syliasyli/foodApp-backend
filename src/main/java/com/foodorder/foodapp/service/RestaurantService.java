package com.foodorder.foodapp.service;

import com.foodorder.foodapp.model.Restaurant;

import java.util.List;

public interface RestaurantService {
    Restaurant createRestaurant(Restaurant restaurant);
    Restaurant updateRestaurant(Long id, Restaurant updatedRestaurant);
    Restaurant getRestaurantById(Long id);
    List<Restaurant> getAllRestaurants();
    void deleteRestaurant(Long id);
}
