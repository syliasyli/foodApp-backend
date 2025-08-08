package com.foodorder.foodapp.controller;

import com.foodorder.foodapp.model.Category;
import com.foodorder.foodapp.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //  Indique que cette classe est un contrôleur REST qui renvoie des données JSON
@RequestMapping("/api/categories") // Toutes les routes commenceront par /api/categories
public class CategoryController {

    @Autowired // Injection automatique du service CategoryService par Spring
    private CategoryService categoryService;

    // 🔹 1. Créer une catégorie
    @PostMapping // HTTP POST → pour créer un nouvel élément
    public Category createCategory(@RequestBody Category category) {
        // @RequestBody → Permet de convertir automatiquement le JSON envoyé par le front-end en objet Category
        return categoryService.createCategory(category); //  Appel du service pour sauvegarder la catégorie
    }

    //  2. Récupérer une catégorie par ID
    @GetMapping("/{id}") //  HTTP GET → récupère un élément spécifique
    public Category getCategoryById(@PathVariable Long id) {
        // @PathVariable → Récupère la valeur de l'ID directement depuis l'URL
        return categoryService.getCategoryById(id); //  Retourne la catégorie trouvée
    }

    //  3. Récupérer toutes les catégories
    @GetMapping //  HTTP GET → liste tous les éléments
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories(); //  Retourne la liste de toutes les catégories
    }

    //  4. Mettre à jour une catégorie
    @PutMapping("/{id}") //  HTTP PUT → pour modifier un élément existant
    public Category updateCategory(@PathVariable Long id, @RequestBody Category updatedCategory) {
        //  Passe l'ID à modifier + les nouvelles données
        return categoryService.updateCategory(id, updatedCategory);
    }

    //  5. Supprimer une catégorie
    @DeleteMapping("/{id}") //  HTTP DELETE → supprime un élément
    public String deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id); // Supprime la catégorie en appelant le service
        return "Catégorie supprimée avec succès !"; // Message de confirmation
    }
}
