PLACE_MARCHE
1. Présentation du projet
PLACE_MARCHE est une application de gestion de place de marché développée en Java avec une base de données MySQL.

Elle permet de mettre en relation des vendeurs et des clients afin de faciliter la gestion et la vente de produits.

Le projet a été réalisé dans le cadre d'un travail de développement informatique.
2. Objectifs du projet
Les principaux objectifs sont :
- Gérer les utilisateurs de la plateforme.
- Permettre aux vendeurs de gérer leurs offres.
- Permettre aux clients de consulter les offres.
- Gérer les paniers et les commandes.
- Gérer les paiements et les livraisons.
- Permettre à l'administrateur de gérer la plateforme.
3. Technologies utilisées
- Langage : Java 21
- Base de données : MySQL
- Gestion du projet : Maven
- Éditeur de code : Visual Studio Code
- Connexion à la base de données : JDBC
4. Les principaux utilisateurs
L'application comporte trois types d'utilisateurs :
Administrateur
- Gérer les utilisateurs.
- Gérer les produits et les offres.
- Consulter les commandes.
- Gérer les paiements et les livraisons.
- Consulter les commissions.
Vendeur
- Ajouter des offres.
- Consulter ses offres.
- Rechercher des offres.
- Modifier ou supprimer ses offres.
Client
- Consulter les offres.
- Effectuer des achats.
- Gérer son panier et ses commandes.
5. Fonctionnalités principales
- Connexion des utilisateurs.
- Gestion des comptes.
- Gestion des offres.
- Gestion des paniers.
- Gestion des commandes.
- Gestion des paiements.
- Gestion des livraisons.
- Gestion des commissions.
6. Installation et exécution
Prérequis
Avant de lancer le projet, il faut installer :
- Java JDK 21.
- Apache Maven.
- MySQL.
Étape 1 : Récupérer le projet
Cloner le dépôt GitHub :
git clone https://github.com/gueyeatta163-spec/projet_PLACE_MARCHE.git
Étape 2 : Ouvrir le dossier
Ouvrir le dossier projet_PLACE_MARCHE dans Visual Studio Code.
Étape 3 : Configurer la base de données
Créer une base de données MySQL appelée :
CREATE DATABASE place_marche;
Configurer les informations de connexion à la base de données dans le projet.
Étape 4 : Compiler le projet
Depuis le dossier principal du projet, exécuter :
mvn clean compile
Étape 5 : Lancer l'application
Exécuter :
mvn exec:java
L'application affiche ensuite le menu de connexion.
7. Organisation du projet
Le projet est organisé en plusieurs parties :
- dao : gestion des échanges avec la base de données.
- modele : représentation des données et des objets.
- ui : menus et interfaces en console.
- util : classes utilitaires.
- App.java : point de démarrage de l'application.
8. Dépôt GitHub
Le code source du projet est disponible ici :

https://github.com/gueyeatta163-spec/projet_PLACE_MARCHE
9. Conclusion
PLACE_MARCHE est un projet qui permet de mettre en pratique les connaissances en programmation Java, en gestion de bases de données MySQL et en organisation d'une application avec Maven.