# Projet Musée : Manuel d'Utilisation

---

## I - Installation ##

Pour installer et exécuter l'application, suivez ces étapes :

1. Clonez le dépôt ou téléchargez les fichiers sources.
2. Ouvrez le fichier `src\fr\univrennes\istic\l2gen\Main.java` dans votre environnement de développement préféré.
3. Compilez et exécutez le fichier pour lancer l'application.

---

## II - Utilisation de l'application ##

## Interface Utilisateur

L'interface graphique est divisée en deux sections principales :

### **Section gauche : Configuration des paramètres**

![Section de gauche](doc/img/Section_gauche.png)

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

![Section de droite](doc/img/Section_droite.png)

- **Visualisation des données** :
    - Trois diagrammes interactifs représentant les statistiques basées sur les critères sélectionnés.
    - Une légende explicative pour chaque diagramme.

- **Liste des musées** :
    - Affiche les musées correspondant aux critères sélectionnés.
    - Chaque musée est accompagné de son URL cliquable.
    - Cliquez sur un musée pour afficher sa "carte d'identité" détaillée.

## Rapport

![Rapport](doc/img/Rapport.png)

En cours de Rédaction !!!

---

## III - Fonctionnalités supplémentaires ##

- **Personnalisation de l'interface graphique** :
    - Ajout de couleurs variées pour l'arrière-plan.
    - **Boutons personnalisés** :

        ![Boutons personnaliser](doc/img/Bouton_personnaliser.png)

        - Remplacement des `JButton` standards par des versions personnalisées avec des formes et couleurs spécifiques, ainsi qu'un espacement ajusté entre les boutons.
        - Effet visuel : changement de couleur des boutons lorsque la souris survole la zone.
        - Changement de couleur en rouge lors d'un clic sur un bouton.
        - Animation pour les trois boutons de sélection du "type de graphique" : lorsqu'un bouton est cliqué, il devient plus foncé tandis que les autres reviennent à leur état par défaut.

    - **Composants personnalisés** :

        ![JComboBox](doc/img/JComboBox.png)

        - Remplacement des `JComboBox` standards par des versions personnalisées avec des formes et couleurs adaptées.
        - Personnalisation de la `ScrollBar` pour une apparence unique (couleur et forme).
    - Animation du bouton `JToggleButton` "Musées protégés", avec un changement de couleur dynamique (vert à rouge) et inversement.

- **Critères de filtrage avancés** :
    - Ajout de critères comme les musées protégés pour une recherche plus précise dans la section droite.

- **Gestion des erreurs** :
    - Journaux détaillés pour faciliter le débogage.
    - Affichage des erreurs dans une fenêtre graphique `JOptionPane` pour une meilleure expérience utilisateur.

- **Carte d'identité des musées** :

    ![Carte Identité](doc/img/Carte_identite.png)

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

### Compatibilité

| **Système d'exploitation** | **Très bonne** | **Moyenne** | **Faible** |
|----------------------------|----------------|-------------|------------|
| **Windows 11**             | X              | ☐          | ☐          |
| **Arch Linux Plasma 11**   | ☐             | X           | ☐         |
| **Ubuntu**                 | ☐             | X           | ☐         |
| **Hyprland on Arch Linux** | ☐             | X           | ☐         |
| **MacOS**                  | ☐             | ☐           | X          |

**Note**

 * Compatibilité étendue pour Windows utilisation forcer de l'encodage en UTF-8 pour les fichiers (base de données CSV, Diagramme, Rapport, log).
 * Bien sûr la compatibilité n'est pas parfaite, il faudrait des tests approfondis (en dehors de notre zone d'expertise) pour garantir une expérience optimale.

---

## IV - Bibliothèques utilisées ##

### Conversion JSON vers CSV
- **json-20210307.jar** : Utilisée pour créer un tableau JSON et le convertir en fichier CSV.

### Génération de diagrammes au format SVG
- **jsvg-1.7.0.jar** : Permet la création de diagrammes au format SVG.
- **flatlaf-3.5.4.jar** : Fournit un thème moderne pour l'interface graphique.
- **flatlaf-extras-3.5.4.jar** : Extensions supplémentaires pour FlatLaf.

### Tests unitaires
- **junit-4.13.2.jar** : Utilisée pour les tests unitaires afin d'assurer la fiabilité du code.
- **hamcrest-core-1.3.jar** : Permet de formuler des assertions de manière claire et expressive

### Génération des diagrammes
- **L2GEN.jar** : Bibliothèque dédiée à la création des trois types de diagrammes (camembert, barres horizontales, barres verticales).

---

## V - Remarques ##

- Assurez-vous d'utiliser les versions exactes des bibliothèques mentionnées pour éviter tout problème de compatibilité.
- Si vous rencontrez des problèmes, consultez les journaux d'erreurs ou la documentation incluse pour plus d'informations.

Pour toute question ou assistance supplémentaire, nous vous invitons à consulter attentivement la documentation Javadoc incluse dans le projet, pour respecter le RTFM (Read The Fine Manual).
