# Salon de Coiffure - Application Web

Application complète de gestion de salon de coiffure avec prise de rendez-vous en ligne et système d'avis.

## 🏗️ Architecture

- **Backend** : Spring Boot (Java 17)
- **Frontend** : React 18
- **Base de données** : PostgreSQL
- **Architecture** : Multi-modules Maven

## ✨ Fonctionnalités

- **Gestion des salons** : 2 salons avec informations complètes
- **Gestion des coiffeurs** : Profils, spécialités, disponibilités
- **Prise de rendez-vous** : Réservation en ligne avec sélection du coiffeur
- **Système d'avis** : Notes et commentaires clients
- **Interface moderne** : Design responsive et intuitif

## 🚀 Installation

### Prérequis

- Java 17+
- Maven 3.6+
- Node.js 16+
- PostgreSQL 12+

### 1. Base de données

```sql
CREATE DATABASE salon_coiffure;
CREATE USER postgres WITH PASSWORD 'postgres';
GRANT ALL PRIVILEGES ON DATABASE salon_coiffure TO postgres;
```

### 2. Backend Spring Boot

```bash
cd salon-service
mvn spring-boot:run
```

Le serveur démarre sur `http://localhost:8080`

### 3. Frontend React

```bash
cd frontend
npm install
npm start
```

L'application React démarre sur `http://localhost:3000`

## 📁 Structure du projet

```
salon-coiffure/
├── salon-service/                 # Module principal Spring Boot
│   ├── src/main/java/com/salon/
│   │   ├── entity/               # Entités JPA
│   │   ├── repository/           # Repositories JPA
│   │   ├── service/              # Services métier
│   │   ├── controller/           # Contrôleurs REST
│   │   └── SalonApplication.java # Classe principale
│   └── src/main/resources/
│       └── application.yml       # Configuration
├── frontend/                     # Application React
│   ├── src/
│   │   ├── components/           # Composants React
│   │   ├── App.js               # Composant principal
│   │   └── index.js             # Point d'entrée
│   └── public/
│       └── index.html           # HTML principal
└── pom.xml                      # Configuration Maven parent
```

## 🔧 Configuration

### Backend

Le fichier `application.yml` contient la configuration de la base de données :

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/salon_coiffure
    username: postgres
    password: postgres
```

### Frontend

Le proxy est configuré pour pointer vers le backend Spring Boot sur le port 8080.

## 📚 API REST

### Salons
- `GET /api/salons` - Liste des salons
- `GET /api/salons/{id}` - Détails d'un salon
- `POST /api/salons` - Créer un salon
- `PUT /api/salons/{id}` - Modifier un salon
- `DELETE /api/salons/{id}` - Supprimer un salon

### Rendez-vous
- `GET /api/rendez-vous` - Liste des rendez-vous
- `POST /api/rendez-vous` - Créer un rendez-vous
- `GET /api/rendez-vous/coiffeur/{id}/available-slots` - Créneaux disponibles

### Avis
- `GET /api/avis` - Liste des avis
- `POST /api/avis` - Créer un avis
- `GET /api/avis/salon/{id}/average-rating` - Note moyenne d'un salon

## 🎨 Interface utilisateur

- **Page d'accueil** : Présentation des salons et services
- **Nos Salons** : Informations détaillées sur chaque salon
- **Rendez-vous** : Formulaire de prise de rendez-vous
- **Avis** : Consultation et ajout d'avis clients

## 🧪 Tests

### Backend
```bash
cd salon-service
mvn test
```

### Frontend
```bash
cd frontend
npm test
```

## 🚀 Déploiement

### Backend
```bash
cd salon-service
mvn clean package
java -jar target/salon-service-1.0.0.jar
```

### Frontend
```bash
cd frontend
npm run build
```

## 🔒 Sécurité

- Validation des données côté serveur
- Gestion des erreurs et exceptions
- CORS configuré pour le développement

## 📱 Responsive Design

L'interface s'adapte automatiquement aux différentes tailles d'écran (desktop, tablette, mobile).

## 🤝 Contribution

1. Fork le projet
2. Créer une branche feature (`git checkout -b feature/AmazingFeature`)
3. Commit les changements (`git commit -m 'Add some AmazingFeature'`)
4. Push vers la branche (`git push origin feature/AmazingFeature`)
5. Ouvrir une Pull Request

## 📄 Licence

Ce projet est sous licence MIT. Voir le fichier `LICENSE` pour plus de détails.

## 📞 Support

Pour toute question ou problème, veuillez ouvrir une issue sur le repository.
