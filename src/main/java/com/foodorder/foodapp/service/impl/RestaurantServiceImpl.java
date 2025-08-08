package com.foodorder.foodapp.service.impl;

import com.foodorder.foodapp.model.Restaurant;
import com.foodorder.foodapp.repository.RestaurantRepository;
import com.foodorder.foodapp.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RestaurantServiceImpl implements RestaurantService {

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Override
    public Restaurant createRestaurant(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    @Override
    public Restaurant updateRestaurant(Long id, Restaurant updatedRestaurant) {
        Optional<Restaurant> optionalRestaurant = restaurantRepository.findById(id);
        if (optionalRestaurant.isPresent()) {
            Restaurant restaurant = optionalRestaurant.get();
            restaurant.setName(updatedRestaurant.getName());
            restaurant.setDescription(updatedRestaurant.getDescription());
            restaurant.setPhone(updatedRestaurant.getPhone());
            restaurant.setAddress(updatedRestaurant.getAddress());
            // ajoute d'autres champs si besoin
            return restaurantRepository.save(restaurant);
        } else {
            throw new RuntimeException("Restaurant avec ID " + id + " non trouvé !");
        }
    }

    @Override
    public Restaurant getRestaurantById(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant avec ID " + id + " non trouvé !"));
    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    @Override
    public void deleteRestaurant(Long id) {
        if (!restaurantRepository.existsById(id)) {
            throw new RuntimeException("Restaurant avec ID " + id + " non trouvé !");
        }
        restaurantRepository.deleteById(id);
    }
}
