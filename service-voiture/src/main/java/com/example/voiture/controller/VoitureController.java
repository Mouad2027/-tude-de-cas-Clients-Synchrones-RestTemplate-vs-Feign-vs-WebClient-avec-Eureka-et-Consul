package com.example.voiture.controller;

import com.example.voiture.model.Voiture;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Contrôleur REST pour la gestion des voitures
 * 
 * Fournit des endpoints pour récupérer les informations des voitures
 * Utilise une base de données en mémoire pour les besoins de démonstration
 * 
 * Ce service simule un délai de traitement pour rendre les tests de performance
 * plus significatifs lors de la comparaison des différents clients HTTP
 * 
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@RestController
@RequestMapping("/api/cars")
public class VoitureController {

    // Base de données en mémoire pour la démonstration
    private static final Map<Long, Voiture> voitures = new HashMap<>();

    // Initialisation des données de test au démarrage
    static {
        voitures.put(1L, new Voiture(1L, "Toyota", "Yaris", 1L));
        voitures.put(2L, new Voiture(2L, "Honda", "Civic", 2L));
        voitures.put(3L, new Voiture(3L, "Ford", "Focus", 3L));
        voitures.put(4L, new Voiture(4L, "BMW", "Serie 3", 1L));
        voitures.put(5L, new Voiture(5L, "Mercedes", "Classe A", 2L));
    }

    /**
     * Récupère une voiture en fonction de l'identifiant du client propriétaire
     * 
     * Ce endpoint simule un délai de traitement de 20ms pour:
     * - Rendre les tests de performance plus réalistes
     * - Permettre de mieux observer les différences entre les clients HTTP
     * - Simuler une latence réseau ou un temps de traitement base de données
     * 
     * @param clientId Identifiant du client dont on recherche la voiture
     * @return Objet Voiture associé au client, ou une voiture "Unknown" si non trouvée
     */
    @GetMapping("/byClient/{clientId}")
    public Voiture getVoitureByClientId(@PathVariable Long clientId) {
        // Simulation d'un délai de traitement (20ms)
        try {
            Thread.sleep(20);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Recherche et retour de la voiture correspondant au client
        return voitures.values().stream()
                .filter(v -> v.getClientId().equals(clientId))
                .findFirst()
                .orElse(new Voiture(0L, "Unknown", "N/A", clientId));
    }
}
