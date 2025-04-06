# Projet Musée : Manuel d'Utilisation

## I - Installation

Pour installer et exécuter l'application, suivez ces étapes :

1. Clonez le dépôt ou téléchargez les fichiers sources.
2. Ouvrez le fichier `Main.java` dans votre environnement de développement préféré.
3. Compilez et exécutez le fichier pour lancer l'application.

## II - Utilisation de l'application

L'interface graphique est divisée en deux sections principales :

### **Section gauche : Configuration des paramètres**

- **Critères de filtrage des musées** :
    - Sélectionnez parmi une liste de domaines thématiques.
    - Filtrez par département et/ou région.
    - Activez l'option pour inclure uniquement les musées historiques.
    - Deux boutons sont disponibles :
        - **Réinitialiser** : Réinitialise tous les critères sélectionnés.
        - **Aléatoire** : Génère des critères de manière aléatoire.

- **Type de graphique à afficher** :
    - Diagramme en camembert.
    - Diagramme en barres horizontales.
    - Diagramme en barres verticales.

- **Résumé des critères sélectionnés** :
    - Affiche un récapitulatif clair des critères choisis.

### **Section droite : Résultats**

- **Visualisation des données** :
    - Trois diagrammes interactifs représentant les statistiques basées sur les critères sélectionnés.
    - Une légende explicative pour chaque diagramme.

- **Liste des musées** :
    - Affiche les musées correspondant aux critères sélectionnés.
    - Chaque musée est accompagné de son URL cliquable.
    - Cliquez sur un musée pour afficher sa "carte d'identité" détaillée.

## III - Fonctionnalités supplémentaires

- **Personnalisation de l'interface graphique** :
    - Ajout de couleurs variées pour l'arrière-plan.
    - Animation du bouton `JToggleButton` "Musées protégés", avec un changement de couleur dynamique (vert à rouge) et inversement.

- **Critères de filtrage avancés** :
    - Ajout de critères comme les musées protégés pour une recherche plus précise dans la section droite.

- **Gestion des erreurs** :
    - Journaux détaillés pour faciliter le débogage.
    - Affichage des erreurs dans une fenêtre graphique `JOptionPane` pour une meilleure expérience utilisateur.

- **Carte d'identité des musées** :
    - Informations détaillées accessibles en cliquant sur un musée dans la liste, organisées en quatre rubriques :
        1. **Informations de base** :
            - Nom officiel du musée.
            - Région, département, ville, et adresse.
            - Domaine thématique.
        2. **Autres informations** :
            - Année de création.
            - Catégorie du musée.
        3. **À découvrir** :
            - Histoire autour du musée.
            - Thème principal du musée.
            - Statut de protection du bâtiment (pour les musées historiques).
            - Lien cliquable vers le site officiel du musée.
        4. **À visiter** :
            - Coordonnées géographiques pour une redirection vers Google Maps en cliquant sur "Voir sur la carte".

## IV - Remarques

Pour toute question ou assistance supplémentaire, nous vous invitons à consulter attentivement la documentation Javadoc incluse dans le projet, pour respecter le RTFM (Read The Fine Manual).
