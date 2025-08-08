package com.foodorder.foodapp.controller;

import com.foodorder.foodapp.model.DeliveryInfo;
import com.foodorder.foodapp.service.DeliveryInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // ✅ Indique que cette classe est un contrôleur REST qui retourne du JSON
@RequestMapping("/api/delivery-info") // ✅ Toutes les routes de ce contrôleur commenceront par /api/delivery-info
public class DeliveryInfoController {

    @Autowired // ✅ Injection du service qui gère la logique de DeliveryInfo
    private DeliveryInfoService deliveryInfoService;

    /**
     * 🔹 1. Créer une nouvelle information de livraison
     * @param deliveryInfo Objet DeliveryInfo envoyé dans le corps de la requête
     * @return L'objet DeliveryInfo sauvegardé
     */
    @PostMapping
    public DeliveryInfo createDeliveryInfo(@RequestBody DeliveryInfo deliveryInfo) {
        // @RequestBody permet de convertir le JSON reçu en objet Java
        return deliveryInfoService.createDeliveryInfo(deliveryInfo);
    }

    /**
     * 🔹 2. Mettre à jour une information de livraison
     * @param id ID de la DeliveryInfo à mettre à jour
     * @param updatedInfo Nouvelles données envoyées dans le corps de la requête
     * @return L'objet DeliveryInfo mis à jour
     */
    @PutMapping("/{id}")
    public DeliveryInfo updateDeliveryInfo(@PathVariable Long id, @RequestBody DeliveryInfo updatedInfo) {
        return deliveryInfoService.updateDeliveryInfo(id, updatedInfo);
    }

    /**
     * 🔹 3. Récupérer une information de livraison par ID
     * @param id ID de la DeliveryInfo recherchée
     * @return L'objet DeliveryInfo trouvé
     */
    @GetMapping("/{id}")
    public DeliveryInfo getDeliveryInfoById(@PathVariable Long id) {
        return deliveryInfoService.getDeliveryInfoById(id);
    }

    /**
     * 🔹 4. Récupérer toutes les informations de livraison
     * @return Liste de toutes les DeliveryInfo
     */
    @GetMapping
    public List<DeliveryInfo> getAllDeliveryInfos() {
        return deliveryInfoService.getAllDeliveryInfos();
    }

    /**
     * 🔹 5. Supprimer une information de livraison
     * @param id ID de la DeliveryInfo à supprimer
     * @return Message de confirmation
     */
    @DeleteMapping("/{id}")
    public String deleteDeliveryInfo(@PathVariable Long id) {
        deliveryInfoService.deleteDeliveryInfo(id);
        return "Information de livraison supprimée avec succès !";
    }
}
