# 📘 TP Spring Boot — Application Web Java

> **Étudiant :** Chighaly Khairy
> **Matricule :** C25496
> **Module :** Travaux Pratiques Spring Boot

---

## 🎯 Présentation du Projet

Application web complète développée avec **Spring Boot**, permettant la gestion d'un catalogue de produits et d'un blog avec commentaires.
L'interface utilise **Thymeleaf** pour le rendu côté serveur avec un design moderne et une expérience utilisateur soignée.

---

## ✅ Fonctionnalités

### TP1 — Gestion des Produits
| Fonctionnalité | Description |
|---|---|
| 📋 Lister | Affichage de tous les produits |
| ➕ Ajouter | Formulaire de création d'un produit |
| ✏️ Modifier | Édition des informations d'un produit |
| 🗑️ Supprimer | Suppression d'un produit avec confirmation |
| 🔌 API REST | CRUD complet sur `/api/produits` (`GET`, `POST`, `PUT`, `DELETE`) |

### TP2 — Blog avec Commentaires
| Fonctionnalité | Description |
|---|---|
| 📰 Articles | Lister, publier et supprimer des articles |
| 💬 Commentaires | Ajouter des commentaires sur un article |
| ✔️ Validation | Contrôle des formulaires avec affichage des erreurs |

---

## 🔒 Sécurité

- **Spring Security** avec authentification par formulaire HTML
- **BCrypt** pour l'encodage des mots de passe
- Deux niveaux de rôles : `USER` et `ADMIN`

### Comptes de test

| Identifiant | Mot de passe | Rôle |
|---|---|---|
| `user` | `password` | USER |
| `admin` | `password` | ADMIN |

---

## 🛠️ Stack Technique

| Technologie | Version |
|---|---|
| Java | 21 |
| Spring Boot | 3.4.5 |
| Spring Security | 6 |
| Spring Data JPA | — |
| Thymeleaf | — |
| H2 Database (dev) | — |
| MySQL (prod) | — |
| Lombok | — |
| Maven | — |

---

## 🚀 Lancer l'Application

### Prérequis
- Java 21+
- Maven 3.6+

### Démarrage en profil développement (H2 en mémoire)

```bash
mvn spring-boot:run
```

L'application est disponible sur : 👉 [http://localhost:8080](http://localhost:8080)

La console H2 est disponible sur : 👉 [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

### Démarrage en profil production (MySQL)

```bash
mvn spring-boot:run -Dspring.profiles.active=prod
```

---

## 🧪 Tests

```bash
mvn test
```

Tests unitaires couvrant les services `ProduitService` et `BlogService` avec JUnit 5 et Mockito.

---

## 🏗️ Architecture du Projet

```
src/
├── main/
│   ├── java/com/example/tp/
│   │   ├── config/          # ConfigurationSecurite, GestionnaireExceptionsGlobal
│   │   ├── controller/      # ControleurPrincipal, ProduitRestControleur
│   │   ├── model/           # Produit, Article, Commentaire
│   │   ├── repository/      # ProduitRepository, ArticleRepository, CommentaireRepository
│   │   └── service/         # ProduitService, BlogService
│   └── resources/
│       ├── templates/       # Vues Thymeleaf HTML (accueil, produits, blog...)
│       ├── static/css/      # Feuilles de style personnalisées
│       └── application.yml  # Configuration multi-profils (dev / prod)
└── test/                    # Tests JUnit 5 + Mockito
```

---

## 🌐 Endpoints Disponibles

### Interface Web
| Route | Description |
|---|---|
| `GET /` | Page d'accueil |
| `GET /products` | Catalogue des produits |
| `GET /products/{id}/edit` | Formulaire de modification |
| `GET /blog` | Liste des articles |
| `GET /blog/{id}` | Détail d'un article |

### API REST
| Méthode | Route | Description |
|---|---|---|
| `GET` | `/api/produits` | Lister tous les produits |
| `POST` | `/api/produits` | Créer un produit |
| `GET` | `/api/produits/{id}` | Obtenir un produit |
| `PUT` | `/api/produits/{id}` | Modifier un produit |
| `DELETE` | `/api/produits/{id}` | Supprimer un produit |

---

*Réalisé dans le cadre du cours de développement Spring Boot.*
