# Projet Java : Gestion des Budgets Municipaux (Dauphine City)

Ce projet a été réalisé dans le cadre de l'unité d'enseignement **Java-Objet** (Licence 3 Informatique - Paris Dauphine, 2025-2026).

Il simule le processus de décision d'une équipe municipale devant sélectionner un ensemble de projets sous contraintes budgétaires. Le problème est modélisé sous la forme d'un **Sac à Dos Multidimensionnel** et résolu via différentes approches algorithmiques (Gloutons et HillClimbing).

## 📋 Fonctionnalités

Le projet se divise en trois grandes parties :

1.  **Simulation de l'Équipe Municipale** :
    * Génération de projets avec titres et descriptions cohérents (via des **Experts**).
    * Attribution des bénéfices (via un **Élu**).
    * Estimation des coûts Économiques, Sociaux et Environnementaux (via des **Évaluateurs**).
    * Possibilité de créer l'équipe manuellement ou d'utiliser une équipe par défaut.

2.  **Modélisation du Problème (Sac à Dos)** :
    * Transformation des projets en objets mathématiques.
    * **Mode Impact** : 3 contraintes (Budget Éco, Social, Environnemental).
    * **Mode Secteur** : 5 contraintes basées sur les secteurs (Sport, Santé, Éducation, Culture, Attractivité Éco).
    * **Lecture de fichier** : Importation d'instances standards (format OR-Library).

3.  **Algorithmes de Résolution** :
    * **Glouton par Ajout** : Basé sur l'heuristique "True Value" (Utilité / Somme des coûts).
    * **Glouton par Retrait/Ajout** : Combine une phase de retrait (pour rendre la solution admissible) et une phase de remplissage.
        * Critères supportés : *True Value*, *RatioMax ($f_{max}$)*, et *Ratio Dynamique ($f_{nv}$)*.
    * **Hill Climbing** : Recherche locale pour améliorer une solution initiale en explorant le voisinage (k-échanges).

## 📂 Structure du Projet

Le code source est organisé dans le dossier `src/` selon les packages suivants :

* **`Equipe_Municipale`** : Classes métier (`Elu`, `evaluateur`, `expert`, `projet`, `Equipe_Muni`). Gère la logique de création des données.
* **`sacADos`** : Classes de modélisation (`Objet`, `Sac`) et utilitaire de conversion (`VersSacADos`).
* **`solveur.glouton`** : Implémentation des algorithmes gloutons (`GloutonAjouterSolveur`, `GloutonRetraitSolver`, `GloutonRetraitNvSolver`) et interface `Solver`.
* **`sol_HillClimping`** : Implémentation de l'algorithme de descente (recherche locale).
* **`Main_Lancement`** : Contient le point d'entrée principal (`Main.java`) avec le menu interactif.

## 🚀 Installation et Exécution

### Prérequis
* **Java JDK** : Version 8 ou supérieure.
* Un IDE Java (Eclipse, IntelliJ, VS Code) est recommandé.

### Compilation et Lancement

1.  **Via un IDE (Recommandé)** :
    * Importez le dossier `Projet_Java_Dauphine_Final` comme projet Java.
    * Ouvrez le fichier `src/Main_Lancement/Main.java`.
    * Exécutez le fichier (Run As > Java Application).

2. Via un terminal 
    * Depuis ~/City_Funding_Java executer : ```javac -encoding UTF-8 -d bin \
  $(find src -name '*.java' \
    ! -name 'module-info.java' \
    ! -name '*Test.java')```

## 📖 Guide d'Utilisation

Une fois l'application lancée, suivez les étapes logiques du menu interactif :

### Étape 1 : Initialisation de l'équipe
Au démarrage, choisissez si vous souhaitez configurer l'équipe municipale manuellement (`o`) ou utiliser la configuration par défaut (`n`).

### Étape 2 : Menu Principal
Le programme fonctionne par étapes successives :

1.  **Générer des projets** (Option 1) ou en ajouter manuellement (Option 2).
    * *Note : Il est conseillé de générer entre 5 et 10 projets pour commencer.*
2.  **Créer le problème (Le Sac)** :
    * Option 3 : Définir des budgets pour l'impact Écologique, Social et Environnemental.
    * Option 4 : Définir des budgets par Secteur (Sport, Santé, etc.).
    * Option 5 : Charger un fichier `.dat` (format OR-Library).
3.  **Lancer un Solveur** :
    * Choisissez parmi les algorithmes (Options 6 à 10) pour trouver la meilleure combinaison de projets respectant les budgets.

## 🛠️ Auteurs

Projet réalisé par :
* **Charles Baudoux**
* **Eliot Cassidy**
* **Alexandre Irazoqui**

---
*Ce projet respecte les consignes de programmation orientée objet : encapsulation, héritage, polymorphisme et utilisation des interfaces.*
