package com.example.client.model;

/**
 * Classe modèle représentant une Voiture côté client
 * 
 * Cette classe DTO (Data Transfer Object) est utilisée pour désérialiser
 * les données reçues du microservice SERVICE-VOITURE
 * 
 * Doit correspondre exactement à la structure JSON retournée par le service distant
 * pour permettre une désérialisation automatique par Jackson
 * 
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
public class Voiture {
    
    /** Identifiant unique de la voiture */
    private Long id;
    
    /** Marque du véhicule (ex: Toyota, Honda, BMW) */
    private String marque;
    
    /** Modèle du véhicule (ex: Yaris, Civic, Serie 3) */
    private String modele;
    
    /** Identifiant du client propriétaire de cette voiture */
    private Long clientId;

    /**
     * Constructeur par défaut requis pour la désérialisation JSON
     */
    public Voiture() {
    }

    /**
     * Constructeur avec tous les paramètres
     * 
     * @param id Identifiant unique de la voiture
     * @param marque Marque du véhicule
     * @param modele Modèle du véhicule
     * @param clientId Identifiant du client propriétaire
     */
    public Voiture(Long id, String marque, String modele, Long clientId) {
        this.id = id;
        this.marque = marque;
        this.modele = modele;
        this.clientId = clientId;
    }

    // === Getters et Setters ===
    
    /**
     * Récupère l'identifiant de la voiture
     * @return L'identifiant unique
     */
    public Long getId() {
        return id;
    }

    /**
     * Définit l'identifiant de la voiture
     * @param id L'identifiant à définir
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Récupère la marque du véhicule
     * @return La marque
     */
    public String getMarque() {
        return marque;
    }

    /**
     * Définit la marque du véhicule
     * @param marque La marque à définir
     */
    public void setMarque(String marque) {
        this.marque = marque;
    }

    /**
     * Récupère le modèle du véhicule
     * @return Le modèle
     */
    public String getModele() {
        return modele;
    }

    /**
     * Définit le modèle du véhicule
     * @param modele Le modèle à définir
     */
    public void setModele(String modele) {
        this.modele = modele;
    }

    /**
     * Récupère l'identifiant du client propriétaire
     * @return L'identifiant du client
     */
    public Long getClientId() {
        return clientId;
    }

    /**
     * Définit l'identifiant du client propriétaire
     * @param clientId L'identifiant du client à définir
     */
    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }
}
}
