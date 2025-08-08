package com.foodorder.foodapp.controller;

import com.foodorder.foodapp.model.Restaurant;
import com.foodorder.foodapp.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // ✅ Indique que cette classe est un contrôleur REST
@RequestMapping("/api/restaurants") // ✅ Toutes les routes commenceront par /api/restaurants
public class RestaurantController {

    @Autowired // ✅ Injection du service RestaurantService
    private RestaurantService restaurantService;

    /**
     * 🔹 1. Créer un nouveau restaurant
     * @param restaurant Objet Restaurant reçu en JSON
     * @return Restaurant créé
     */
    @PostMapping
    public Restaurant createRestaurant(@RequestBody Restaurant restaurant) {
        // @RequestBody → Convertit le JSON reçu en objet Java
        return restaurantService.createRestaurant(restaurant);
    }

    /**
     * 🔹 2. Mettre à jour un restaurant
     * @param id ID du restaurant à mettre à jour
     * @param updatedRestaurant Nouvelles données
     * @return Restaurant mis à jour
     */
    @PutMapping("/{id}")
    public Restaurant updateRestaurant(@PathVariable Long id, @RequestBody Restaurant updatedRestaurant) {
        return restaurantService.updateRestaurant(id, updatedRestaurant);
    }

    /**
     * 🔹 3. Récupérer un restaurant par ID
     * @param id ID du restaurant
     * @return Restaurant trouvé
     */
    @GetMapping("/{id}")
    public Restaurant getRestaurantById(@PathVariable Long id) {
        return restaurantService.getRestaurantById(id);
    }

    /**
     * 🔹 4. Récupérer tous les restaurants
     * @return Liste de tous les restaurants
     */
    @GetMapping
    public List<Restaurant> getAllRestaurants() {
        return restaurantService.getAllRestaurants();
    }

    /**
     * 🔹 5. Supprimer un restaurant
     * @param id ID du restaurant à supprimer
     * @return Message de confirmation
     */
    @DeleteMapping("/{id}")
    public String deleteRestaurant(@PathVariable Long id) {
        restaurantService.deleteRestaurant(id);
        return "Restaurant supprimé avec succès !";
    }
}
