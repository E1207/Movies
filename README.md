# Gestion de Films — API REST Spring Boot

[![CI](../../actions/workflows/ci.yml/badge.svg)](../../actions/workflows/ci.yml)

API REST CRUD multi-modules Maven pour gérer un catalogue de **films** et leurs **réalisateurs**.

---

## Architecture

```
gestion-films/                     ← parent POM (packaging=pom)
├── films-domain/                  ← entités JPA + DTOs (pas de Spring Web)
├── films-service/                 ← logique métier + repositories JPA
└── films-web/                     ← API REST + main Spring Boot
```

## Prérequis

- JDK 25+
- Maven 3.9+

## Build complet

```bash
mvn clean install
```

L'ordre Reactor est respecté : `films-domain` → `films-service` → `films-web`.

## Lancement en développement (H2 en mémoire)

```bash
mvn -pl films-web spring-boot:run
```

ou via le JAR :

```bash
java -jar films-web/target/films-web-exec.jar
```

## Lancement en production (PostgreSQL)

```bash
java -jar films-web/target/films-web-exec.jar --spring.profiles.active=prod
```

Variables d'environnement requises :

| Variable | Description |
|----------|-------------|
| `DB_URL` | URL JDBC PostgreSQL (ex : `jdbc:postgresql://localhost:5432/films`) |
| `DB_USERNAME` | Nom d'utilisateur |
| `DB_PASSWORD` | Mot de passe |

## Console H2 (mode dev)

Accessible sur **http://localhost:8080/h2-console**

- JDBC URL : `jdbc:h2:mem:films`
- User : `sa`
- Password : *(vide)*

## Endpoints

| Méthode | URL | Description | Statut succès |
|---------|-----|-------------|---------------|
| `POST` | `/api/films` | Créer un film | 201 Created |
| `GET` | `/api/films` | Lister (paginé) | 200 OK |
| `GET` | `/api/films/{id}` | Récupérer un film | 200 OK |
| `PUT` | `/api/films/{id}` | Modifier un film | 200 OK |
| `DELETE` | `/api/films/{id}` | Supprimer un film | 204 No Content |

## Exemples curl

```bash
# Créer un film
curl -X POST http://localhost:8080/api/films \
  -H "Content-Type: application/json" \
  -d '{"titre":"Inception","annee":2010,"dureeMinutes":148,"realisateurNom":"Christopher Nolan"}'

# Lister les films (page 0, taille 10)
curl "http://localhost:8080/api/films?page=0&size=10"

# Récupérer un film par id
curl http://localhost:8080/api/films/1

# Modifier un film
curl -X PUT http://localhost:8080/api/films/1 \
  -H "Content-Type: application/json" \
  -d '{"titre":"Inception","annee":2010,"dureeMinutes":148,"realisateurNom":"Christopher Nolan"}'

# Supprimer un film
curl -X DELETE http://localhost:8080/api/films/1
```

---

## Profils Maven vs Profils Spring

| Critère | Profil **Maven** (`mvn -P prod`) | Profil **Spring** (`--spring.profiles.active=prod`) |
|---------|----------------------------------|-----------------------------------------------------|
| **Phase** | Build | Exécution |
| **Activation** | `-P <profil>` en ligne de commande | `--spring.profiles.active=<profil>` ou variable d'env |
| **Usage** | Modifier plugins, dépendances, configuration du build | Charger `application-prod.yml`, activer des beans conditionnels |
| **Recompilation** | Oui (le build change) | Non (le même JAR change de comportement) |

**En résumé** : le profil Maven agit au moment de la **compilation/packaging**, tandis que le profil Spring agit à **l'exécution**. On peut ainsi livrer un seul JAR et le déployer en dev (H2) ou en prod (PostgreSQL) simplement en changeant le profil Spring — sans recompiler.
