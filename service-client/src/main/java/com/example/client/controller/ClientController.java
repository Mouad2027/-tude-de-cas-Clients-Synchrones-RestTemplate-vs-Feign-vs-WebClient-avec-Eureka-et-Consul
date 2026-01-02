package com.example.client.controller;

import com.example.client.client.VoitureFeignClient;
import com.example.client.model.Voiture;
import com.example.client.service.VoitureClientRest;
import com.example.client.service.VoitureClientWeb;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur REST exposant trois approches différentes de communication HTTP synchrone
 * Permet une comparaison directe entre RestTemplate, Feign Client et WebClient
 * 
 * Chaque endpoint récupère les mêmes données mais utilise une technologie différente,
 * facilitant ainsi l'analyse comparative des performances et de la simplicité du code
 * 
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@RestController
@RequestMapping("/api/clients")
public class ClientController {

    @Autowired
    private VoitureClientRest voitureClientRest;

    @Autowired
    private VoitureFeignClient voitureFeignClient;

    @Autowired
    private VoitureClientWeb voitureClientWeb;

    /**
     * Récupère une voiture en utilisant RestTemplate (approche classique)
     * RestTemplate est l'approche traditionnelle de Spring pour les appels HTTP synchrones
     * 
     * @param id Identifiant du client
     * @return Objet Voiture associé au client
     */
    @GetMapping("/{id}/car/rest")
    public Voiture getCarWithRestTemplate(@PathVariable Long id) {
        return voitureClientRest.getVoitureByClientId(id);
    }

    /**
     * Récupère une voiture en utilisant Feign Client (approche déclarative)
     * Feign permet de déclarer des clients HTTP avec une interface simple
     * Réduit considérablement le code boilerplate
     * 
     * @param id Identifiant du client
     * @return Objet Voiture associé au client
     */
    @GetMapping("/{id}/car/feign")
    public Voiture getCarWithFeign(@PathVariable Long id) {
        return voitureFeignClient.getVoitureByClientId(id);
    }

    /**
     * Récupère une voiture en utilisant WebClient (approche réactive moderne)
     * WebClient est le client HTTP moderne de Spring WebFlux
     * Utilisé ici en mode synchrone avec block() pour les besoins de comparaison
     * 
     * @param id Identifiant du client
     * @return Objet Voiture associé au client
     */
    @GetMapping("/{id}/car/webclient")
    public Voiture getCarWithWebClient(@PathVariable Long id) {
        return voitureClientWeb.getVoitureByClientId(id);
    }
}
