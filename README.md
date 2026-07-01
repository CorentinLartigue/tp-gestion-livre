# TP : Gestion de livre

## Contexte
Application de gestion d'une liste de livres. Un livre est caractérisé uniquement par son titre et son auteur.

## Fonctionnalités principales
- Ajout d'un nouveau livre.
- Listing de tous les livres triés par ordre alphabétique.

## Architecture
Le projet suit une organisation orientée métier (Architecture Hexagonale / DDD), avec la séparation suivante :
- `domain/model` : Modèle de données métier.
- `domain/port` : Interfaces définissant les interactions avec l'extérieur.
- `domain/usecase` : Logique applicative et actions possibles.