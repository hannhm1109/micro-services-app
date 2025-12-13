# Application Microservices avec Chatbot IA

Application e-commerce basée sur une architecture microservices avec chatbot intelligent intégré.

## Architecture

### Services développés

1. **customer-service** (port 8081) - Gestion des clients
2. **inventory-service** (port 8082) - Gestion des produits  
3. **billing-service** (port 8083) - Gestion des factures
4. **gateway-service** (port 8888) - API Gateway
5. **discovery-service** (port 8761) - Eureka Server
6. **config-service** (port 9999) - Configuration centralisée
7. **chatbot-service** (port 8084) - Chatbot IA avec RAG

### Technologies

- Spring Boot 3.3.5 / 3.5.7
- Spring Cloud 2024.0.0
- Spring AI 1.1.0-M4
- OpenAI GPT-4
- Eureka Discovery
- Spring Cloud Gateway
- OpenFeign
- Telegram Bots API
- H2 Database

## Chatbot Service - Fonctionnalités

Le chatbot-service intègre :
- Spring AI avec GPT-4
- Système RAG pour réponses contextualisées
- Accès aux microservices via OpenFeign
- Bot Telegram interactif
- Tools IA pour interroger les services

### Exemples d'utilisation
```
User: Liste tous les clients
Bot: [Interroge customer-service] Voici les clients : Mohamed, Imane, Yassine

User: Produits disponibles ?
Bot: [Interroge inventory-service] Liste des produits...

User: Facture numéro 1 ?
Bot: [Interroge billing-service] Détails de la facture #1...
```

## Démarrage

### Ordre de lancement
```bash
# 1. Config Service
cd config-service && mvn spring-boot:run

# 2. Discovery Service  
cd discovery-service && mvn spring-boot:run

# 3. Gateway Service
cd gateway-service && mvn spring-boot:run

# 4. Business Services
cd customer-service && mvn spring-boot:run
cd inventory-service && mvn spring-boot:run
cd billing-service && mvn spring-boot:run

# 5. Chatbot Service
cd chatbot-service && mvn spring-boot:run
```

### Vérification

- Eureka Dashboard : `http://localhost:8761`
- Gateway : `http://localhost:8888`
- Chatbot API : `http://localhost:8084/chat?message=Hello`

## Configuration

Voir les fichiers `application.properties.example` dans chaque service.

Clés API requises :
- `OPENAI_API_KEY` pour le chatbot
- `TELEGRAM_API_KEY` pour le bot Telegram

## Repositories

- Configuration : https://github.com/hannhm1109/config-ecom-app
- Chatbot standalone : https://github.com/hannhm1109/chatbot-spring-ai

## Travail réalisé

- TP1 : Architecture microservices complète
- TP2 Partie 1 : Chatbot Telegram avec Spring AI
- TP2 Partie 2 : Système RAG
- TP2 Partie 3 : Intégration chatbot dans microservices

## Auteur

Hanane - ENSET
