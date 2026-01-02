package com.example.voiture;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Application principale du microservice Voiture
 * Fournit des endpoints REST pour la gestion des informations de voitures
 * S'enregistre auprès d'un service de découverte (Eureka ou Consul)
 * 
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@SpringBootApplication
@EnableDiscoveryClient // Active l'enregistrement auprès du service de découverte
public class ServiceVoitureApplication {
    
    /**
     * Point d'entrée de l'application Spring Boot
     * 
     * @param args Arguments de ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(ServiceVoitureApplication.class, args);
    }
}
