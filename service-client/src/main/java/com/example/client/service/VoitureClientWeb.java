package com.example.client.service;

import com.example.client.model.Voiture;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Service client utilisant WebClient pour les appels HTTP
 * 
 * WebClient est le client HTTP moderne de Spring WebFlux, conçu pour la programmation réactive
 * Avantages: API fluide et moderne, support natif de la réactivité, non-bloquant par défaut
 * Dans ce TP, utilisé en mode synchrone avec block() pour faciliter la comparaison
 * 
 * WebClient est recommandé par Spring pour tous les nouveaux développements
 * remplaçant progressivement RestTemplate
 * 
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@Service
public class VoitureClientWeb {

    private final WebClient webClient;

    /**
     * Constructeur avec injection du WebClient.Builder
     * Le builder est configuré avec @LoadBalanced dans WebClientConfig
     * 
     * @param webClientBuilder Builder WebClient configuré avec load balancing
     */
    public VoitureClientWeb(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    /**
     * Récupère une voiture depuis le microservice SERVICE-VOITURE
     * 
     * WebClient construit une requête HTTP de manière fluide:
     * 1. get() - Définit la méthode HTTP GET
     * 2. uri() - Spécifie l'URL (résolue via le service de découverte)
     * 3. retrieve() - Exécute la requête
     * 4. bodyToMono() - Convertit la réponse en Mono (type réactif)
     * 5. block() - Bloque pour obtenir le résultat de manière synchrone
     * 
     * Note: En production réactive, on éviterait block() et on retournerait directement le Mono
     * 
     * @param clientId Identifiant du client propriétaire de la voiture
     * @return Objet Voiture correspondant au client
     */
    public Voiture getVoitureByClientId(Long clientId) {
        return webClient.get()
                .uri("http://SERVICE-VOITURE/api/cars/byClient/" + clientId)
                .retrieve()
                .bodyToMono(Voiture.class)
                .block(); // block() utilisé ici uniquement pour démonstration synchrone
    }
}
