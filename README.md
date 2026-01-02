# Étude de Cas : Clients Synchrones (RestTemplate vs Feign vs WebClient) avec Eureka et Consul

## 👨‍💻 Auteur

**Goaichi Mouad**  
[![GitHub](https://img.shields.io/badge/GitHub-Mouad2027-blue?style=flat&logo=github)](https://github.com/Mouad2027)

## 📝 Description

Ce projet est une étude de cas comparative des trois principales approches de clients HTTP synchrones dans l'écosystème Spring:
- **RestTemplate** - L'approche classique et traditionnelle
- **Feign Client** - L'approche déclarative de Netflix
- **WebClient** - L'approche moderne et réactive (utilisée en mode synchrone)

Le projet utilise une architecture microservices avec:
- Service de découverte (Eureka/Consul)
- Microservice Voiture (fournisseur de données)
- Microservice Client (consommateur utilisant les 3 approches)

## 🎥 Démos Vidéo
*   **Démo Eureka** : [Voir la vidéo](https://drive.google.com/file/d/1m8cR7ili39HJjAQ5XPjtz8vTT1oi8Bt8/view?usp=sharing)
*   **Démo Consul** : [Voir la vidéo](https://drive.google.com/file/d/1n0zva7Xy6IVlNvgQD3M6O8bKTYv3YmFX/view?usp=sharing)

## 📄 Rapport
*   **Rapport Livrable** : [Télécharger le PDF](https://drive.google.com/file/d/1znnU7TeAHcvp-QIJ54Ibu3uWQgktcAN6/view?usp=sharing)

## 🛠️ Technologies Utilisées

- Java 17
- Spring Boot 3.2.0
- Spring Cloud 2023.0.0
- Netflix Eureka
- OpenFeign
- Spring WebFlux
- Maven

## 📂 Structure du Projet

```
microservices-lab/
├── discovery-service/    # Service Eureka pour la découverte
├── service-voiture/      # Microservice fournisseur
└── service-client/       # Microservice consommateur (3 approches)
```

## 🚀 Démarrage

### Prérequis
- JDK 17 ou supérieur
- Maven 3.6+

### Lancement des services

1. Démarrer le service de découverte:
```bash
cd discovery-service
mvn spring-boot:run
```

2. Démarrer le service voiture:
```bash
cd service-voiture
mvn spring-boot:run
```

3. Démarrer le service client:
```bash
cd service-client
mvn spring-boot:run
```

### Accès aux services

- **Eureka Dashboard**: http://localhost:8761
- **Service Voiture**: http://localhost:8082
- **Service Client**: http://localhost:8081

## 📊 Endpoints de Test

Tester les trois approches avec le même client (ID: 1):

```bash
# Avec RestTemplate
curl http://localhost:8081/api/clients/1/car/rest

# Avec Feign
curl http://localhost:8081/api/clients/1/car/feign

# Avec WebClient
curl http://localhost:8081/api/clients/1/car/webclient
```

## 📖 Comparaison des Approches

| Critère | RestTemplate | Feign Client | WebClient |
|---------|-------------|--------------|-----------|
| **Code** | Plus verbeux | Très concis | API fluide |
| **Approche** | Impérative | Déclarative | Réactive/Impérative |
| **Maintenance** | En mode maintenance | Activement maintenu | Recommandé |
| **Courbe d'apprentissage** | Facile | Moyenne | Moyenne-Élevée |
| **Performance** | Bonne | Bonne | Excellente |

## 📜 Licence

Projet éducatif - Libre d'utilisation

---

⭐ Si ce projet vous a été utile, n'hésitez pas à le mettre en favoris!
