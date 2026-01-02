package com.example.client.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configuration Spring pour WebClient
 * 
 * Cette classe configure un builder WebClient avec load balancing activé
 * WebClient est le client HTTP moderne de Spring WebFlux, recommandé pour
 * remplacer RestTemplate dans les nouvelles applications
 * 
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@Configuration
public class WebClientConfig {

    /**
     * Crée un bean WebClient.Builder avec support du load balancing
     * 
     * @LoadBalanced active l'intégration avec le service de découverte:
     * - Résolution automatique des noms de services
     * - Load balancing réactif entre les instances
     * - Support de la programmation non-bloquante
     * 
     * Le builder permet de créer des instances WebClient personnalisées
     * tout en conservant la configuration de load balancing
     * 
     * @return Builder WebClient configuré pour le load balancing
     */
    @Bean
    @LoadBalanced
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }
}
