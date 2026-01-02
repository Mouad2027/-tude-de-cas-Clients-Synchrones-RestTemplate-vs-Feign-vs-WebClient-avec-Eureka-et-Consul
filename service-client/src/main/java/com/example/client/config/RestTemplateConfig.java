package com.example.client.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * Configuration Spring pour RestTemplate
 * 
 * Cette classe configure un bean RestTemplate avec load balancing activé
 * L'annotation @LoadBalanced permet à RestTemplate de résoudre les noms de services
 * via le service de découverte (Eureka/Consul) et d'appliquer le load balancing
 * 
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@Configuration
public class RestTemplateConfig {

    /**
     * Crée un bean RestTemplate avec support du load balancing
     * 
     * @LoadBalanced active l'intégration avec le service de découverte:
     * - Résolution automatique des noms de services (ex: "SERVICE-VOITURE")
     * - Load balancing client-side entre les instances disponibles
     * - Intégration avec Ribbon pour la distribution des requêtes
     * 
     * @return Instance de RestTemplate configurée pour le load balancing
     */
    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
