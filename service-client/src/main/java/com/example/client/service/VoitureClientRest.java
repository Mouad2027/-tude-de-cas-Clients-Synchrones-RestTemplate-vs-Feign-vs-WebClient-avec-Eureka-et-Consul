package com.example.client.service;

import com.example.client.model.Voiture;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 * Service client utilisant RestTemplate pour les appels HTTP
 * 
 * RestTemplate est l'approche classique de Spring pour effectuer des requêtes HTTP synchrones
 * Avantages: Simple, bien documenté, largement utilisé dans les applications legacy
 * Inconvénients: Code plus verbeux, API moins moderne
 * 
 * Note: RestTemplate est en mode maintenance depuis Spring 5.0
 * Spring recommande WebClient pour les nouveaux développements
 * 
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@Service
public class VoitureClientRest {

    @Autowired
    private RestTemplate restTemplate; // Injecté avec @LoadBalanced pour le load balancing

    /**
     * Récupère une voiture depuis le microservice SERVICE-VOITURE
     * 
     * Le nom "SERVICE-VOITURE" est résolu par le service de découverte (Eureka/Consul)
     * RestTemplate avec @LoadBalanced gère automatiquement la résolution du service
     * et le load balancing entre les instances disponibles
     * 
     * @param clientId Identifiant du client propriétaire de la voiture
     * @return Objet Voiture correspondant au client
     */
    public Voiture getVoitureByClientId(Long clientId) {
        String url = "http://SERVICE-VOITURE/api/cars/byClient/" + clientId;
        return restTemplate.getForObject(url, Voiture.class);
    }
}
