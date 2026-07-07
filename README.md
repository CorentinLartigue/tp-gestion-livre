# TP : Gestion de livre

## Contexte
Application de gestion d'une liste de livres. Un livre est caractérisé uniquement par son titre et son auteur.

## Fonctionnalités principales
- Ajout d'un nouveau livre.
- Listing de tous les livres triés par ordre alphabétique.
- Réservation d'un livre (un livre déjà réservé ne peut pas l'être à nouveau).

## Prérequis et Installation
- **Java 21**
- **Docker** : Requis pour l'exécution des tests (via Testcontainers).

## Lancement de l'application
L'application peut théoriquement être lancée localement via la tâche Gradle Spring Boot :
```bash
./gradlew bootRun
```
⚠️ **Note** : Dans le contexte pédagogique de ce TP, l'application n'a pas vocation à être exécutée manuellement. Aucune base de données locale autonome n'est fournie. Le but du projet est de valider le fonctionnement et l'architecture **exclusivement via l'automatisation des tests**.

## Commandes utiles (Tests)
Le projet est couvert par plusieurs niveaux de tests. Voici comment les lancer individuellement :
- **Tests unitaires** : `./gradlew test`
- **Tests d'intégration** : `./gradlew testIntegration`
- **Tests de composants (E2E)** : `./gradlew testComponent`
- **Tests d'architecture** : `./gradlew testArchitecture`
- **Linter de code** : `./gradlew detekt`
- **Lancer tous les tests** : `./gradlew clean build`

## Architecture Hexagonale (DDD)
Le projet suit une organisation orientée métier, séparant clairement la logique métier de l'infrastructure :
- **`domain/model`** : Modèle de données métier (`Book`).
- **`domain/port`** : Interfaces définissant les interactions avec l'extérieur (`BookRepository`).
- **`domain/usecase`** : Logique applicative et ordonnancement (`BookUseCase`).
- **`infrastructure/driving`** : Adaptateur d'entrée (API REST avec Spring Web, `BookController`).
- **`infrastructure/driven`** : Adaptateur de sortie (Accès aux données avec `NamedParameterJdbcTemplate` et PostgreSQL).

## Stack Technique
- **Langage** : Kotlin
- **Framework** : Spring Boot
- **Base de données** : PostgreSQL
- **Migrations** : Liquibase

## Stratégie de Tests
Le projet applique une méthodologie stricte de tests logiciels (TDD, Pyramide des tests) :
- **Qualité du code (Linting)** : Analyse statique avec `Detekt` pour garantir les conventions Kotlin.
- **Tests Unitaires** : Isolation complète avec `Kotest` et `MockK` (pour la logique métier).
- **Tests d'Intégration** : Validation de l'infrastructure avec `MockMvc` (côté Web) et `Testcontainers` (côté BDD).
- **Tests de Composants (E2E)** : Validation des parcours fonctionnels de bout-en-bout avec `Cucumber` (langage Gherkin) et `RestAssured`.
- **Tests d'Architecture** : Vérification automatique du respect des règles de l'Architecture Hexagonale (isolation du domaine) avec `ArchUnit`.

## Intégration Continue (CI/CD)
Un pipeline **GitHub Actions** est configuré pour :
- Compiler le projet.
- Exécuter l'ensemble des suites de tests.
- Générer et publier les rapports de tests et de couverture de code (JaCoCo).