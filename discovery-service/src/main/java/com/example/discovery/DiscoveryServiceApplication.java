package com.example.discovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Application serveur Eureka pour la découverte de services
 * Permet l'enregistrement et la découverte dynamique des microservices
 * Fournit un registre centralisé des instances de services disponibles
 * 
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@SpringBootApplication
@EnableEurekaServer // Active le serveur Eureka pour la découverte de services
public class DiscoveryServiceApplication {
    
    /**
     * Point d'entrée de l'application Eureka Server
     * 
     * @param args Arguments de ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(DiscoveryServiceApplication.class, args);
    }
}
