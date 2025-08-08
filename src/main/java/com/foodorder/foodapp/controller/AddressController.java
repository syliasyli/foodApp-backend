package com.foodorder.foodapp.controller;

import com.foodorder.foodapp.model.Address;
import com.foodorder.foodapp.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // ✅ Indique que cette classe est un contrôleur REST
@RequestMapping("/api/addresses") // ✅ Toutes les routes commenceront par /api/addresses
public class AddressController {

    @Autowired // ✅ Injection du service qui gère la logique des adresses
    private AddressService addressService;

    /**
     * 🔹 1. Créer une nouvelle adresse
     * @param address L'objet Address reçu en JSON dans le corps de la requête
     * @return L'adresse créée et sauvegardée en base
     */
    @PostMapping
    public Address createAddress(@RequestBody Address address) {
        // @RequestBody → convertit le JSON reçu en objet Java
        return addressService.createAddress(address);
    }

    /**
     * 🔹 2. Mettre à jour une adresse existante
     * @param id ID de l'adresse à mettre à jour
     * @param updatedAddress Nouvelles données envoyées dans le corps de la requête
     * @return L'adresse mise à jour
     */
    @PutMapping("/{id}")
    public Address updateAddress(@PathVariable Long id, @RequestBody Address updatedAddress) {
        // @PathVariable → récupère l'ID depuis l'URL
        return addressService.updateAddress(id, updatedAddress);
    }

    /**
     * 🔹 3. Récupérer une adresse par son ID
     * @param id ID de l'adresse
     * @return L'adresse trouvée
     */
    @GetMapping("/{id}")
    public Address getAddressById(@PathVariable Long id) {
        return addressService.getAddressById(id);
    }

    /**
     * 🔹 4. Récupérer toutes les adresses
     * @return Liste de toutes les adresses
     */
    @GetMapping
    public List<Address> getAllAddresses() {
        return addressService.getAllAddresses();
    }

    /**
     * 🔹 5. Supprimer une adresse
     * @param id ID de l'adresse à supprimer
     * @return Message de confirmation
     */
    @DeleteMapping("/{id}")
    public String deleteAddress(@PathVariable Long id) {
        addressService.deleteAddress(id);
        return "Adresse supprimée avec succès !";
    }
}
