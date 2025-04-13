<div align="center">
    <img src="doc/img/Icone.png" alt="CurioData" />
</div>

## Sommaire

- [Installation](#i---installation)
- [Utilisation de l'application](#ii---utilisation-de-lapplication)
    - [Interface Utilisateur](#a---interface-utilisateur)
        - [Section gauche : Configuration des paramètres](#1---section-gauche--configuration-des-paramètres)
        - [Section droite : Résultats](#2---section-droite--résultats)
    - [Rapport](#b---rapport)
- [Fonctionnalités supplémentaires](#iii---fonctionnalités-supplémentaires)
    - [Personnalisation de l'interface graphique](#a---personnalisation-de-linterface-graphique)
    - [Critères de filtrage avancés](#b---critères-de-filtrage-avancés)
    - [Gestion des erreurs](#c---gestion-des-erreurs)
    - [Carte d'identité des musées](#d---carte-didentité-des-musées)
    - [Compatibilité](#e---compatibilité)
- [Bibliothèques utilisées](#iv---bibliothèques-utilisées)
- [Contributions](#v---contribution)
- [Remarques](#vi---remarques)

## I - Installation

Pour installer et exécuter l'application, suivez ces étapes :

1. Clonez le dépôt ou téléchargez les fichiers sources.
2. Ouvrez le fichier `src\fr\univrennes\istic\l2gen\Main.java` dans votre environnement de développement préféré.
3. Compilez et exécutez le fichier pour lancer l'application.

## II - Utilisation de l'application

### A - Interface Utilisateur

---

L'interface graphique est divisée en deux sections principales :

#### 1 - Section gauche : Configuration des paramètres

<div align="center">
    <img src="doc/img/Section_gauche.png" alt="Section de gauche" />
</div>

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

#### 2 - Section droite : Résultats

<div align="center">
    <img src="doc/img/Section_droite.png" alt="Section de droite" />
</div>

- **Visualisation des données** :
    - Trois diagrammes interactifs représentant les statistiques basées sur les critères sélectionnés.
    - Une légende explicative pour chaque diagramme.

- **Liste des musées** :
    - Affiche les musées correspondant aux critères sélectionnés.
    - Chaque musée est accompagné de son URL cliquable.
    - Cliquez sur un musée pour afficher sa "carte d'identité" détaillée.

### B - Rapport

---

![Rapport_1](doc/img/Rapport_1.png)

En cours de Rédaction !!!

![Rapport_2](doc/img/Rapport_2.png)

En cours de Rédaction !!!

## III - Fonctionnalités supplémentaires

### A - Personnalisation de l'interface graphique :

---

- Ajout de couleurs variées pour l'arrière-plan.

    - **Boutons personnalisés** :

        ![Bouton](doc/img/Bouton.png)

        - Remplacement des `JButton` standards par des versions personnalisées avec des formes et couleurs spécifiques, ainsi qu'un espacement ajusté entre les boutons.
        - Effet visuel : changement de couleur des boutons lorsque la souris survole la zone.
        - Changement de couleur en rouge lors d'un clic sur un bouton.
        - Animation pour les trois boutons de sélection du "type de graphique" : lorsqu'un bouton est cliqué, il devient plus foncé tandis que les autres reviennent à leur état par défaut.

        ![ToggleButton](doc/img/ToggleButton.png)
    
        - Animation du bouton `JToggleButton` "Musées protégés", avec un changement de couleur dynamique (vert à rouge) et inversement.

    - **Composants personnalisés** :

        ![JComboBox](doc/img/JComboBox.png)

        - Remplacement des `JComboBox` standards par des versions personnalisées avec des formes et couleurs adaptées.
        - Personnalisation de la `ScrollBar` pour une apparence unique (couleur et forme).
        - Remplacement du `ToggleButton` pour une apparence personnaliser (forme, animation).

### B - Critères de filtrage avancés :

---

- Ajout de critères comme les musées protégés pour une recherche plus précise dans la section droite.

### C - Gestion des erreurs :

---

#### 1 - Journaux et Fenêtres d'Alerte
- **Journaux détaillés** : Toutes les erreurs sont enregistrées dans des fichiers journaux pour faciliter le débogage.
- **Fenêtres graphiques** : Les erreurs sont affichées dans des fenêtres `JOptionPane` pour une meilleure expérience utilisateur.

#### 2 - Classification des Erreurs et Actions Associées

Les erreurs sont classées en trois catégories principales, chacune avec des actions spécifiques en fonction de leur gravité :

1. **_Erreur Fonctionnelle_** :
    - **Description** : Erreurs dues à une mauvaise saisie ou une action incorrecte de l'utilisateur.
    - **Exemple** : 
    > Saisie d'un critère de recherche invalide.
    - **Action** : Affichage d'un message d'erreur clair et informatif.

2. **_Erreur Critique_** :
    - **Description** : Erreurs liées au traitement des données, comme une incohérence dans les fichiers ou une opération non valide.
    - **Exemple** : 
    > Échec de la conversion d'un fichier JSON en CSV.
    - **Actions** :
        - Enregistrement de l'erreur dans un journal détaillé.
        - Affichage d'un message d'erreur critique pour informer l'utilisateur.

3. **_Erreur Fatale_** :
    - **Description** : Erreurs graves empêchant l'application de fonctionner correctement.
    - **Exemple** : 
    > Fichier de configuration manquant ou corrompu.
    - **Actions** :
        - Enregistrement de l'erreur dans un journal détaillé.
        - Affichage d'un message d'erreur fatal pour l'utilisateur.
        - Arrêt immédiat de l'application pour éviter des comportements imprévisibles.

### D - Carte d'identité des musées :

---

<div align="center">
    <img src="doc/img/Carte_identite.png" alt="Carte Identité" />
</div>

Informations détaillées accessibles en cliquant sur un musée dans la liste, organisées en quatre rubriques :

1. **_Informations de base_** :
    - Nom officiel du musée.
    - Région, département, ville, et adresse.
    - Domaine thématique.
2. **_Autres informations_** :
    - Année de création.
    - Catégorie du musée.
3. **_À découvrir_** :
    - Histoire autour du musée.
    - Thème principal du musée.
    - Statut de protection du bâtiment (pour les musées historiques).
    - Lien cliquable vers le site officiel du musée.
4. **_À visiter_** :
    - Coordonnées géographiques pour une redirection vers Google Maps en cliquant sur "Voir sur la carte".

### E - Compatibilité

---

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

## IV - Bibliothèques utilisées

### A - Conversion JSON vers CSV

---

- [json-20210307.jar](https://jar-download.com/artifacts/org.json/json/20210307/source-code) : Utilisée pour créer un tableau JSON et le convertir en fichier CSV.

### B - Génération de diagrammes au format SVG

---

- [jsvg-1.7.0.jar](https://github.com/weisJ/jsvg) : Permet la création de diagrammes au format SVG.
- [flatlaf-3.5.4.jar](https://mvnrepository.com/artifact/com.formdev/flatlaf) : Fournit un thème moderne pour l'interface graphique.
- [flatlaf-extras-3.5.4.jar](https://github.com/JFormDesigner/FlatLaf) : Extensions supplémentaires pour FlatLaf.

### C - Tests unitaires

---

- [junit-4.13.2.jar](https://mvnrepository.com/artifact/junit/junit/4.13.2) : Utilisée pour les tests unitaires afin d'assurer la fiabilité du code.
- [hamcrest-core-1.3.jar](https://mvnrepository.com/artifact/org.hamcrest/hamcrest-core/1.3) : Permet de formuler des assertions de manière claire et expressive

### D - Génération des diagrammes

---

- [L2GEN.jar](https://gitlab2.istic.univ-rennes1.fr/equiniou/L2GENND) : Bibliothèque dédiée à la création des trois types de diagrammes (camembert, barres horizontales, barres verticales).

## V - Contribution

<div align="center">
  <table> 
      <td align="center">
        <a href="CONTRIBUTING.md">
          <img src="https://avatars.githubusercontent.com/u/00000001?v=4" width="100px;" alt="Avatar"/><br />
          <sub><b>Ewen Quiniou</b></sub>
        </a>
        <br />
      </td>
      <td align="center">
        <a href="CONTRIBUTING.md">
          <img src="https://avatars.githubusercontent.com/u/00000002?v=4" width="100px;" alt="Avatar"/><br />
          <sub><b>Gabriel Salaün</b></sub>
        </a>
        <br />
      </td>
      <td align="center">
        <a href="CONTRIBUTING.md">
          <img src="doc/img/avatar_Jolan.png" width="100px;" alt="Avatar"/><br />
          <sub><b>Jolan Vautrain</b></sub>
        </a>
        <br />
      </td>
      <td align="center">
        <a href="CONTRIBUTING.md">
          <img src="https://avatars.githubusercontent.com/u/00000006?v=4" width="100px;" alt="Avatar"/><br />
          <sub><b>Lalo Lucas</b></sub>
        </a>
        <br />
      </td>
      <td align="center">
        <a href="CONTRIBUTING.md">
          <img src="https://avatars.githubusercontent.com/u/00000007?v=4" width="100px;" alt="Avatar"/><br />
          <sub><b>Valentin Mariette</b></sub>
        </a>
        <br />
      </td>
      <td align="center">
        <a href="CONTRIBUTING.md">
          <img src="https://avatars.githubusercontent.com/u/00000003?v=4" width="100px;" alt="Avatar"/><br />
          <sub><b>Pierre Lecoz</b></sub>
        </a>
        <br />
      </td>
  </table>
</div>

Nous rappelons que les images proviennent d'internet et ne correspondent pas à notre aspect.

## VI - Remarques

- Assurez-vous d'utiliser les versions exactes des bibliothèques mentionnées pour éviter tout problème de compatibilité.
- Si vous rencontrez des problèmes, consultez les journaux d'erreurs ou la documentation incluse pour plus d'informations.

Pour toute question ou assistance supplémentaire, nous vous invitons à consulter attentivement la documentation Javadoc incluse dans le projet, pour respecter le RTFM (Read The Fine Manual).
