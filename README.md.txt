# Application Microservices - Gestion de Factures

## Description
Application basée sur une architecture microservices permettant de gérer les factures contenant des produits et appartenant à un client.

## Architecture

### Services développés
1. **customer-service** (port 8081) - Gestion des clients
2. **inventory-service** (port 8082) - Gestion des produits
3. **billing-service** (port 8083) - Gestion des factures avec OpenFeign
4. **gateway-service** (port 8888) - Spring Cloud Gateway avec routage dynamique
5. **discovery-service** (port 8761) - Eureka Discovery Service
6. **config-service** (port 9999) - Service de configuration centralisée

### Technologies utilisées
- Spring Boot 3.3.5
- Spring Cloud (Gateway, Config, Eureka)
- Spring Data JPA & REST
- OpenFeign
- H2 Database
- Lombok

## Configuration

### Repository de configuration
Les configurations des microservices sont externalisées dans un repository Git :
- **URL** : https://github.com/hannhm1109/config-ecom-app

## Démarrage de l'application

### Ordre de démarrage (IMPORTANT !)
1. **config-service** - Démarre en premier
2. **discovery-service** - Eureka Server
3. **gateway-service** - API Gateway
4. **customer-service** - Service clients
5. **inventory-service** - Service produits
6. **billing-service** - Service factures

### URLs d'accès

#### Via Gateway (recommandé)
```
http://localhost:8888/CUSTOMER-SERVICE/customers
http://localhost:8888/INVENTORY-SERVICE/products
http://localhost:8888/BILLING-SERVICE/bills/1
```

#### Accès direct aux services
```
http://localhost:8081/customers
http://localhost:8082/products
http://localhost:8083/bills/1
```

#### Eureka Dashboard
```
http://localhost:8761
```

## Screenshots

### Eureka Dashboard - Tous les services enregistrés
![Eureka Dashboard](screenshots/eureka.png)

### Customer Service via Gateway
![Customers](screenshots/customers.png)

### Inventory Service via Gateway
![Products](screenshots/products.png)

### Billing Service avec OpenFeign
![Bills](screenshots/bills.png)

### Services en cours d'exécution
![Services Running](screenshots/services-running.png)

## Fonctionnalités implémentées

### ✅ customer-service
- Gestion CRUD des clients
- Endpoints REST générés automatiquement avec Spring Data REST
- Configuration externalisée

### ✅ inventory-service
- Gestion CRUD des produits
- Endpoints REST avec Spring Data REST

### ✅ billing-service
- Gestion des factures
- Communication avec customer-service et inventory-service via **OpenFeign**
- Récupération des données clients et produits de façon dynamique

### ✅ gateway-service
- Routage dynamique vers les microservices
- Configuration automatique des routes via Eureka Discovery

### ✅ discovery-service (Eureka)
- Enregistrement automatique de tous les services
- Service discovery pour la communication inter-services

### ✅ config-service
- Configuration centralisée pour tous les microservices
- Synchronisation avec repository Git

## Structure du projet
```
micro-services-app/
├── billing-service/
├── config-service/
├── customer-service/
├── discovery-service/
├── gateway-service/
├── inventory-service/
├── screenshots/
├── README.md
├── pom.xml
└── .gitignore
```

## Auteur
**Hanane** - TP Architecture Microservices