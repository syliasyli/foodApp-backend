package com.foodorder.foodapp.controller;

import com.foodorder.foodapp.model.Order;
import com.foodorder.foodapp.model.Payment;
import com.foodorder.foodapp.service.OrderService;
import com.foodorder.foodapp.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController //  Indique que cette classe est un contrôleur REST
@RequestMapping("/api/payments") //  Toutes les routes commenceront par /api/payments
public class PaymentController {

    @Autowired
    private PaymentService paymentService; // Injection du service qui gère la logique de paiement

    @Autowired
    private OrderService orderService; //Injection du service des commandes (pour vérifier et associer un paiement à une commande)

    /**
     * 🔹 1. Créer un paiement pour une commande
     * @param orderId ID de la commande à payer
     * @param method Méthode de paiement (ex: "card", "cash")
     * @param amount Montant à payer
     */
    @PostMapping("/order/{orderId}")
    public Payment createPayment(
            @PathVariable Long orderId, //  Récupère l'ID de la commande depuis l'URL
            @RequestParam String method, //  Méthode de paiement envoyée en paramètre
            @RequestParam Double amount // Montant à payer envoyé en paramètre
    ) {
        // Récupérer la commande par son ID
        Order order = orderService.getOrderById(orderId);
        if (order == null) {
            throw new RuntimeException("Commande non trouvée !");
        }

        //  Créer l'objet Payment avec les infos reçues
        Payment payment = new Payment();
        payment.setOrder(order); // Associer la commande
        payment.setMethod(method); // Méthode de paiement
        payment.setAmount(amount); // Montant payé
        payment.setPaymentDate(LocalDateTime.now()); // Date du paiement
        payment.setSuccessful(false); // Statut initial = pas encore validé

        // Sauvegarder le paiement
        return paymentService.createPayment(order, method, amount) ;
    }

    /**
     * Mettre à jour le statut d'un paiement
     * @param paymentId ID du paiement
     * @param successful Nouveau statut (true = réussi, false = échoué)
     */
    @PutMapping("/{paymentId}/status")
    public Payment updatePaymentStatus(
            @PathVariable Long paymentId,
            @RequestParam boolean successful
    ) {
        // Appelle le service pour mettre à jour le statut
        return paymentService.updateStatus(paymentId, successful);
    }

    /**
     * Récupérer un paiement par son ID
     */
    @GetMapping("/{id}")
    public Payment getPaymentById(@PathVariable Long id) {
        return paymentService.getPaymentById(id);
    }

    /**
     *   Récupérer tous les paiements (admin)
     */
    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }

    /**
     *  Récupérer un paiement par l'ID d'une commande
     */
    @GetMapping("/order/{orderId}")
    public Payment getPaymentByOrderId(@PathVariable Long orderId) {
        return paymentService.getPaymentById(orderId);
    }
}
