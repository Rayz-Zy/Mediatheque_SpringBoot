# Médiathèque

Catalogue des films de médiathèques : une API **Spring Boot** (JPA + MySQL) et un front **Next.js**.

```
Mediatheque/
├── mediatheque_back/    API REST Spring Boot (port 8080)
└── mediatheque_front/   Interface Next.js (port 3000)
```

## Prérequis

- **Java 25** (le back ne compile pas avec une version plus ancienne)
- **Node.js 20+**
- **MySQL** sur `localhost:3306`, utilisateur `root` sans mot de passe (XAMPP, WAMP…)

La base `mediatheque` est créée automatiquement au premier lancement, ainsi que les tables et un jeu de données d'exemple.
Pour changer l'utilisateur ou le mot de passe MySQL : `mediatheque_back/src/main/resources/application.properties`.

## Lancer le projet

1. Démarrer MySQL.
2. Lancer le back :
   ```
   cd mediatheque_back
   ./mvnw spring-boot:run
   ```
   (sous Windows PowerShell : `.\mvnw spring-boot:run`, ou lancer `MediathequeApplication` depuis IntelliJ)
3. Lancer le front dans un autre terminal :
   ```
   cd mediatheque_front
   npm install
   npm run dev
   ```
4. Ouvrir http://localhost:3000

## Endpoints de l'API

Toutes les routes sont préfixées par `/api`.

| Méthode | Route | Description |
|---|---|---|
| GET | `/films` | Tous les films |
| POST | `/films` | Ajouter un film |
| GET | `/films/mediatheque/{nom}` | Films d'une médiathèque |
| GET | `/films/genre/{libelle}` | Films d'un genre |
| GET | `/films/realisateur/{nom}` | Films d'un réalisateur |
| GET | `/films/multi-realisateurs` | Films ayant plusieurs réalisateurs |
| GET | `/films/oscars` | Films triés par nombre d'Oscars |
| GET | `/films/{titre}/acteurs` | Acteurs d'un film |
| GET | `/mediatheques` | Toutes les médiathèques |
| GET | `/genres` | Tous les genres |
| GET | `/realisateurs` | Tous les réalisateurs |
| GET | `/realisateurs/top` | Réalisateur(s) cumulant le plus d'Oscars |
| GET | `/acteurs` | Tous les acteurs |
