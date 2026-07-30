# Internet Movie DataBase

Application Java / JPA qui **importe une base de films au format JSON dans MySQL**, puis permet d'**effectuer des recherches** via un menu console. Projet réalisé dans le cadre d'un TP (conception UML + persistance JPA).

## Stack technique

- **Java 21** / **Maven**
- **JPA** via **Hibernate 7.4**
- **MySQL 8**
- **Jackson** (`jackson-databind`) pour le parsing JSON

## Prérequis

- JDK 21 et Maven
- Un serveur MySQL 8 accessible en local

## Installation

### 1. Créer la base de données

Exécuter le script DDL dans MySQL — il crée le schéma `internet_movie` et l'ensemble des tables :

```bash
mysql -u <user> -p < src/main/resources/META-INF/creation_db.sql
```

### 2. Configurer la connexion

Adapter l'URL, l'utilisateur et le mot de passe dans
`src/main/resources/META-INF/persistence.xml` (bloc `<properties>`).

## Utilisation

Deux applications, **à lancer dans cet ordre** (classes avec `main`) :

### 1. Import des données — `org.castello.IntegrationJson`

Parse `films.json` et remplit la base (à exécuter **une seule fois**, sur une base vide).
L'import s'effectue dans **une transaction unique** et déduplique les données de référence
(langues, pays, genres, lieux de naissance) au fil de l'insertion.

### 2. Menu de recherche — `org.castello.ResearchMenu`

Menu interactif (console) proposant :

1. Filmographie d'un acteur donné
2. Casting d'un film donné
3. Films sortis entre deux années
4. Films communs à deux acteurs
5. Acteurs communs à deux films
6. Films sortis entre deux années avec un acteur donné au casting
7. Quitter

## Structure du projet

```
src/main/java/org/castello/
├── entities/     Entités JPA (Film, Personne, Role, Genre, Langue, Pays, LieuNaissance, LieuTournage)
├── dao/          Couche DAO : AbstractDao<T, ID> générique + une DAO par entité
├── dto/          Objets miroir du JSON, remplis par Jackson (FilmDto, PersonneDto, RoleDto…)
├── services/     IntegrationService : orchestration de l'import + gestion de la transaction
├── utils/        DateParser (dates "March 15 1954"), StringNormalizer (clés de déduplication)
├── IntegrationJson   Point d'entrée de l'import
└── ResearchMenu      Point d'entrée du menu de recherche

src/main/resources/META-INF/
├── persistence.xml   Unité de persistance + connexion JDBC
├── creation_db.sql   Script de création de la base
└── films.json        Jeu de données (≈ 2748 films)

conception/           Diagramme de classes (UML) + Modèle Physique de Données
```

## Notes

- L'import attend une **base vide** : pour relancer, rejouer `creation_db.sql`
  (il repart d'un schéma propre).
- Les données source contiennent quelques irrégularités gérées à l'import : notes avec
  virgule décimale, années sous forme de plage (`1969–1970`), dates en anglais, et doublons
  (films et libellés à casse/accents variables).
