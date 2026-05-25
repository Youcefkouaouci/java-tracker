# Tracker JavaFX

L'objectif est de concevoir une application de composition musicale de type "Tracker" respectant le pattern MVC.

## Fonctionnalités

L'application couvre l'ensemble des besoins fonctionnels du cahier des charges ainsi que des améliorations ergonomiques.

### Fonctionnalités Principales
*   **Piano Virtuel** : Clavier interactif couvrant 2 octaves (C2 à B3) avec gestion des dièses.
*   **Édition de Piste** : Grille de 64 lignes permettant l'ajout et la suppression de notes.
*   **Lecture** : Moteur de lecture séquentielle avec visualisation en temps réel de la ligne active.
*   **Persistance** : Sauvegarde et chargement des projets au format JSON (`.trk`).

### Améliorations
*   **Contrôle au Clavier** : Mapping AZERTY complet pour jouer sur les deux octaves.
*   **Gestion du Tempo** : Slider permettant d'ajuster le BPM en temps réel.
*   **Samples Externes** : Possibilité d'importer des fichiers `.wav` personnalisés.
*   **Interface** : Thème sombre (Dark Mode) via CSS pour un confort visuel accru.

## Architecture Technique

Le projet respecte les standards de développement Java modernes :
*   **Langage** : Java 21
*   **Interface** : JavaFX (FXML + CSS)
*   **Build** : Maven
*   **Tests** : JUnit 5 et Mockito
*   **Données** : Jackson (ObjectMapper) pour la sérialisation

## Instructions de Lancement

Le projet est autonome et inclut les dépendances nécessaires via Maven.

### Prérequis
*   JDK 21 installé.
*   Maven installé et configuré.

### Exécution
À la racine du projet, exécuter la commande :
```bash
mvn javafx:run
```

### Exécution des Tests
Pour lancer la suite de tests unitaires (couvrant la logique métier et les services) :
```bash
mvn test
```

## Auteur
*   **Rania** - ESGI 2ème année
