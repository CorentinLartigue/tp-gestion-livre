# TP : Gestion de livre

## Contexte
Application de gestion d'une liste de livres. Un livre est caractérisé uniquement par son titre et son auteur.

## Fonctionnalités principales
- Ajout d'un nouveau livre.
- Listing de tous les livres triés par ordre alphabétique.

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
- **Tests Unitaires** : Isolation complète avec `Kotest` et `MockK` (pour la logique métier).
- **Tests d'Intégration** : Validation de l'infrastructure avec `MockMvc` (côté Web) et `Testcontainers` (côté BDD).
- **Tests de Composants (E2E)** : Validation des parcours fonctionnels de bout-en-bout avec `Cucumber` (langage Gherkin) et `RestAssured`.

## Intégration Continue (CI/CD)
Un pipeline **GitHub Actions** est configuré pour :
- Compiler le projet.
- Exécuter l'ensemble des suites de tests (`test`, `testIntegration`, `testComponent`).
- Générer et publier les rapports de tests et de couverture de code (JaCoCo).