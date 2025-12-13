# Chatbot Service - Intégration Microservices

Service de chatbot intelligent intégré dans l'architecture microservices avec capacités RAG et accès aux autres services via OpenFeign.

## Description

Le chatbot-service est un microservice qui :
- S'enregistre dans Eureka Discovery Service
- Communique avec les autres services (customer-service, inventory-service, billing-service) via OpenFeign
- Utilise Spring AI avec GPT-4 pour des conversations intelligentes
- Supporte le système RAG (Retrieval Augmented Generation)
- Expose des tools pour interroger les microservices via l'IA
- Intègre un bot Telegram

## Architecture
```
Chatbot Service (port 8084)
├── Eureka Client (s'enregistre dans Discovery Service)
├── OpenFeign Clients (appelle les autres services)
├── Spring AI (GPT-4 + RAG)
├── Telegram Bot
└── Tools Microservices
    ├── getAllCustomers()
    ├── getCustomerById()
    ├── getAllProducts()
    ├── getProductById()
    ├── getAllBills()
    └── getBillById()
```

## Technologies utilisées

- Spring Boot 3.5.7
- Spring Cloud 2024.0.0
- Spring AI 1.1.0-M4
- OpenAI GPT-4
- Eureka Client
- OpenFeign
- Telegram Bots API
- RAG (Retrieval Augmented Generation)

## Configuration

### application.properties
```properties
spring.application.name=chatbot-service
server.port=8084

# OpenAI
spring.ai.openai.api-key=${OPENAI_API_KEY}
spring.ai.openai.chat.options.model=gpt-4o

# Eureka Client
eureka.client.service-url.defaultZone=http://localhost:8761/eureka
eureka.instance.prefer-ip-address=true

# Telegram Bot
telegram.api.key=${TELEGRAM_API_KEY}

# MCP Client
spring.ai.mcp.client.enabled=false
```

## Démarrage

### Ordre de démarrage des services

1. config-service (port 9999)
2. discovery-service (port 8761)
3. gateway-service (port 8888)
4. customer-service (port 8081)
5. inventory-service (port 8082)
6. billing-service (port 8083)
7. **chatbot-service (port 8084)**

### Lancer le chatbot-service
```bash
cd chatbot-service
mvn spring-boot:run
```

Ou dans IntelliJ : Run `HananeNhmBotApplication`

## Fonctionnalités

### 1. Intégration Eureka

Le service s'enregistre automatiquement dans Eureka et peut être découvert par les autres services.

Vérifier : `http://localhost:8761`

### 2. Feign Clients

Le chatbot peut interroger les autres services :

- **CustomerClient** : Accès aux données clients
- **ProductClient** : Accès aux produits
- **BillingClient** : Accès aux factures

### 3. Spring AI Tools

L'IA peut utiliser des tools pour interroger les microservices :
```java
// L'utilisateur demande : "Montre-moi tous les clients"
// L'IA appelle automatiquement : getAllCustomers()

// L'utilisateur demande : "Détails du produit ID 5"
// L'IA appelle automatiquement : getProductById("5")
```

### 4. RAG (Retrieval Augmented Generation)

Upload de documents et recherche sémantique pour réponses contextualisées.
```bash
# Upload un document
curl -X POST -F "file=@document.pdf" http://localhost:8084/documents/upload

# Le bot utilisera le contexte du document pour répondre
```

### 5. Bot Telegram

Interaction via Telegram avec accès à tous les microservices.

## Endpoints

### Chat API
```
GET http://localhost:8084/chat?message=Votre message
```

### Documents (RAG)
```
POST http://localhost:8084/documents/upload
GET http://localhost:8084/documents/search?query=Votre question
```

## Structure du projet
```
chatbot-service/
├── src/main/java/net/hananenhm/hananenhmbot/
│   ├── agents/
│   │   └── AIAgent.java                    # Agent IA principal
│   ├── config/
│   │   ├── ChatClientConfig.java           # Configuration Spring AI
│   │   └── ToolConfig.java                 # Configuration des tools
│   ├── controller/
│   │   ├── ChatController.java             # API REST chat
│   │   └── DocumentController.java         # API REST documents
│   ├── feign/
│   │   ├── CustomerClient.java             # Client Feign customers
│   │   ├── ProductClient.java              # Client Feign products
│   │   └── BillingClient.java              # Client Feign billing
│   ├── rag/
│   │   └── RAGService.java                 # Service RAG
│   ├── telegram/
│   │   └── TelegramBot.java                # Bot Telegram
│   ├── tools/
│   │   └── MicroservicesTools.java         # Tools pour microservices
│   └── HananeNhmBotApplication.java        # Application principale
├── src/main/resources/
│   ├── application.properties
│   └── application.properties.example
└── pom.xml
```

## Exemples d'utilisation

### Via Telegram
```
User: Montre-moi tous les clients
Bot: [Appelle getAllCustomers() via Feign]
     Voici la liste des clients : Mohamed, Imane, Yassine...

User: Quel est le prix du produit ID 10?
Bot: [Appelle getProductById("10")]
     Le produit ID 10 coûte 250€...

User: Détails de la facture 1
Bot: [Appelle getBillById(1)]
     La facture #1 appartient à Mohamed et contient...
```

### Via API REST
```bash
curl "http://localhost:8084/chat?message=Liste des clients"
```

## Intégration complète

### Communication entre services
```
User (Telegram)
    ↓
Chatbot Service
    ↓
Spring AI (GPT-4) décide d'utiliser un tool
    ↓
MicroservicesTools appelle Feign Client
    ↓
Feign Client → Eureka Discovery
    ↓
Eureka renvoie l'adresse du service
    ↓
Appel HTTP vers le service cible
    ↓
Réponse traitée par l'IA
    ↓
Réponse envoyée à l'utilisateur
```

## Travail réalisé

- Partie 1 : Chatbot Telegram avec Spring AI (terminé)
- Partie 2 : Système RAG (terminé)
- Partie 3 : Intégration microservices (terminé)
  - Configuration Eureka Client
  - Création Feign Clients
  - Implémentation Spring AI Tools
  - Intégration avec customer-service, inventory-service, billing-service

## Auteur

Hanane - TP Architecture Microservices avec Chatbot IA
