package com.example.client.client;

import com.example.client.model.Voiture;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Client Feign déclaratif pour communiquer avec le microservice SERVICE-VOITURE
 * 
 * Feign est un client HTTP déclaratif développé par Netflix
 * Il permet de définir des clients REST en utilisant simplement des interfaces Java annotées
 * 
 * Avantages:
 * - Code minimal et déclaratif (pas d'implémentation nécessaire)
 * - Intégration native avec Eureka/Consul pour la découverte de services
 * - Support intégré de Ribbon pour le load balancing
 * - Configuration centralisée et gestion des erreurs simplifiée
 * 
 * L'annotation @FeignClient génère automatiquement l'implémentation au runtime
 * 
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@FeignClient(name = "SERVICE-VOITURE") // Nom du service à appeler (résolu via Eureka/Consul)
public interface VoitureFeignClient {

    /**
     * Récupère une voiture par l'identifiant du client
     * 
     * Cette méthode définit le contrat de l'appel HTTP:
     * - Méthode: GET
     * - Path: /api/cars/byClient/{clientId}
     * - Paramètre: clientId dans l'URL
     * - Retour: Objet Voiture désérialisé automatiquement
     * 
     * Feign génère automatiquement le code de l'appel HTTP, la sérialisation
     * et la gestion des erreurs selon la configuration
     * 
     * @param clientId Identifiant du client propriétaire de la voiture
     * @return Objet Voiture correspondant au client
     */
    @GetMapping("/api/cars/byClient/{clientId}")
    Voiture getVoitureByClientId(@PathVariable Long clientId);
}
