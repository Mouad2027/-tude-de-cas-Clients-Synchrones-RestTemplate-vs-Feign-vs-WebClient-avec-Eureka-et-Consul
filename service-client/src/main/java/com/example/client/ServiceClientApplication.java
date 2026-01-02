package com.example.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Application principale du microservice Client
 * Démontre l'utilisation de trois approches de clients HTTP synchrones:
 * - RestTemplate (approche classique)
 * - Feign Client (approche déclarative)
 * - WebClient (approche réactive en mode synchrone)
 * 
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@SpringBootApplication
@EnableDiscoveryClient // Active l'enregistrement auprès du service de découverte (Eureka/Consul)
@EnableFeignClients    // Active le support des clients Feign déclaratifs
public class ServiceClientApplication {
    
    /**
     * Point d'entrée de l'application Spring Boot
     * 
     * @param args Arguments de ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(ServiceClientApplication.class, args);
    }
}
