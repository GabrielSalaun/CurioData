<!-- LOGO DU PROJET-->
<div align="center">
  <img src="ressources/image/Logo.png" alt="Logo"/>
</div>

<br>

<!--
*** format d'un badge avec img.shields
*** https://img.shields.io/badge/ partie_gris - partie_colorier - couleur ? ajout d'élément
-->
<div align="center">
  <tr>
    <td><img src="https://img.shields.io/badge/Platform-windows_%7C_linux_%7C_macos-a?style=flat-square&logo=linux&logoColor=white"/></td>
  </tr>
  <tr>
    <td><img src="https://img.shields.io/badge/Last_commit-may-a?style=flat-square&logo=github&logoColor=white"/></td>
  </tr>
  <tr>
    <td><img src="https://img.shields.io/badge/All_contributors-6-red?style=rectangle-square&logo=github&logoColor=white"/></td>
  </tr>
  <tr>
    <td><img src="https://img.shields.io/badge/Made_with-Java-a?style=flat-square&logo=python&logoColor=white"/></td>
  </tr>
  <tr>
    <td><img src="https://img.shields.io/badge/Documentation-passing-%7C?style=flat-square&logo=github&logoColor=white"/></td>
  </tr>
  <tr>
    <td><img src="https://img.shields.io/badge/Latest-v05.15-black?style=flat-square&logo=github&logoColor=white"/></td>
  </tr>
  <tr>
    <td><img src="https://img.shields.io/badge/Build-passing-a?style=flat-square&logo=github&logoColor=white"/></td>
  </tr>
</div>

<br>

<p align="center">
  <em>CurioData est une application Java permettant de découvrir des musées adaptés aux critères de l'utilisateur. Grâce à une interface intuitive et des fonctionnalités avancées, explorez des lieux culturels uniques selon vos critères personnalisés.</em>
</p>

<br>
<br>

<!-- TABLE DES MATIERES-->

## Sommaire

- [➤ Installation](#i---installation)
- [➤ Utilisation de l'application](#ii---utilisation-de-lapplication)
  - [➤ Interface Utilisateur](#a---interface-utilisateur)
    - [➤ Section gauche : Configuration des paramètres](#1---section-gauche--configuration-des-paramètres)
    - [➤ Section droite : Résultats](#2---section-droite--résultats)
  - [➤ Rapport](#b---rapport)
    - [➤ Parametre du rapport](#1---parametre-pour-le-rapport)
    - [➤ Visualisation du rapport](#2---visualisation-du-rapport)
- [➤ Fonctionnalités supplémentaires](#iii---fonctionnalités-supplémentaires)
  - [➤ Personnalisation de l'interface graphique](#a---personnalisation-de-linterface-graphique)
  - [➤ Critères de filtrage avancés](#b---critères-de-filtrage-avancés)
  - [➤ Triage de la listes musées](#c---triage-de-la-listes)
  - [➤ Gestion des erreurs](#d---gestion-des-erreurs-)
  - [➤ Carte d'identité des musées](#e---carte-didentité-des-musées)
  - [➤ Compatibilité](#f---compatibilité)
  - [➤ Autres Fonctionnalités](#g---autres-fonctionnalités)
- [➤ Bibliothèques utilisées](#iv---bibliothèques-utilisées)
- [➤ Contributions](#v---contribution)
- [➤ Remarques](#vi---remarques)

<!-- INSTALLATION ET DEMARRAGE -->

## I - Installation et Démarrage

Avant de commencer à utiliser l'application, vous devez l'installer et l'exécuter. Vous pouvez le télécharger par
téléchargez le [fichiers JAR](projetmusee.jar). Ou suivez ces étapes simples :

1. Clonez le dépôt
2. Ouvrez le fichier `src\fr\univrennes\istic\l2gen\Main.java` dans votre environnement de développement préféré.
3. Compilez et exécutez le fichier pour lancer l'application.

<!-- UTILISATION -->

## II - Utilisation de l'application

### A - Interface Utilisateur

![---](ressources/image/rainbow.png)

L'interface graphique est divisée en deux sections principales, nous allons commencer par la partie de gauche :

#### 1 - Section gauche : Configuration des paramètres

<div align="center">
  <img src="doc/images/Section_gauche.png" alt="Section de gauche"/>
</div>

- **Recherche par barre de filtrage** : Une barre de recherche permet de filtrer rapidement tous les critères disponibles (domaine thématique, département, région, ville) en saisissant simplement quelques lettres.

- **Critères de filtrage de base** : Nous pouvons, par exemple, dans cette partie, sélectionner des critères spécifiques pour affiner la recherche des musées.

  - Sélectionnez parmi une liste de domaines thématiques.
  - Filtrez par département, région ou ville.
  - Le champ de sélection **Nom officiel** (JComboBox) permet de rechercher rapidement un musée précis par son nom. En sélectionnant un musée, vous accédez instantanément à des informations détaillées via la carte d'identité dédiée. Pour en savoir plus, consultez la section [Carte d'identité des musées](#e---carte-didentité-des-musées).
  - Activez le **bouton à bascule** pour inclure uniquement les musées historiques ou pour inclure tous les musées.
  - Deux boutons sont disponibles :
    - **Réinitialiser** : Permet de remettre à zéro tous les critères sélectionnés et de revenir à l’état initial de l’application, facilitant ainsi une nouvelle recherche sans avoir à décocher manuellement chaque filtre.
    - **Générer aléatoirement** : Sélectionne automatiquement une combinaison de critères garantissant qu’au moins un musée correspondra à la recherche. Les critères générés respectent les règles suivantes :
      - Le domaine thématique du musée inclut le thème choisi.
      - Le musée est soit non protégé, soit protégé si le filtre "musées protégés" est activé.
      - Le musée correspond à l’un des éléments sélectionnés parmi département, région, ville ou nom officiel.

- **Type de graphique à afficher** : Ensuite, nous pouvons modifier le type de graphique qu'on va afficher dans la partie Résultat à droite et le rapport.
  - Diagramme en camembert.
  - Diagramme en barres horizontales.
  - Diagramme en barres verticales.

<br>
<div align="center">
  <img src="doc/images/Criteres_selectionner.png" alt="Critere selectionner"/>
</div>
<br>
  
- **Afficher Critères selectionner** :  
  Un menu déroulant affiche un récapitulatif clair et dynamique des critères actuellement appliqués (domaines thématiques, régions, départements, villes, etc.). Ce résumé permet à l'utilisateur de visualiser en un coup d'œil l'ensemble des filtres actifs et de les modifier facilement si besoin.  
  <details>
    <summary>Voir les critères sélectionnés</summary>
    <ul>
      <li><strong>Domaines thématiques :</strong> <em>Exemple : Beaux-Arts, Histoire</em></li>
      <li><strong>Régions :</strong> <em>Exemple : Bretagne, Île-de-France</em></li>
      <li><strong>Départements :</strong> <em>Exemple : Ille-et-Vilaine, Paris</em></li>
      <li><strong>Villes :</strong> <em>Exemple : Rennes, Paris</em></li>
      <li><strong>Musées protégés uniquement :</strong> <em>Oui / Non</em></li>
      <li><strong>Type de graphique :</strong> <em>Camembert, Barres horizontales, Barres verticales</em></li>
    </ul>
  </details>

#### 2 - Section droite : Résultats

Cette section présente les musées correspondant aux critères sélectionnés, avec une interface interactive et détaillée. Après avoir défini vos filtres, cliquez sur le bouton `Visualiser les résultats` pour afficher les musées sous forme de liste et de diagrammes.
La recherche applique les règles suivantes :

- **Filtrage géographique et nominatif** :  
  Un musée est sélectionné s’il appartient à l’une des régions, départements, villes ou s’il porte un nom officiel figurant dans les listes de sélection.

- **Filtrage par thèmes** :  
  Si aucune sélection géographique ou nominative n’est faite, mais que des thèmes sont choisis, alors seuls les musées contenant tous les thèmes sélectionnés sont affichés.

- **Filtrage par statut de protection** :  
  Par défaut, les musées protégés sont exclus. Ils ne sont inclus dans les résultats que si l’option « musées protégés » est activée.

- **Visualisation des données** :

  - Trois diagrammes interactifs représentant les statistiques basées sur les critères sélectionnés.

  <!-- Menu déroulant -->
  <details>
    <!-- Résumer de se menu déroulant -->
    <summary>Nombres de musée par année de création</summary>
    <div align="center">
      <img src="doc/images/Diagramme_1.png" alt="Diagramme par rapport années"/>
    </div>
  </details>
  <details>
    <summary>Nombres de musée par critères de sélection</summary>
    <div align="center">
      <img src="doc/images/Diagramme_2.png" alt="Diagramme par rapport critères"/>
    </div>
  </details>
  <details>
    <summary>Nombres de musée par domaines thématiques</summary>
    <div align="center">
      <img src="doc/images/Diagramme_3.png" alt="Diagramme par rapport domaines thématiques"/>
    </div>
  </details>    
  <!-- Saut de Ligne avec br -->
  <br>
    
    - Une légende explicative pour chaque diagramme.

- **Liste des musées** :  
  La liste présente tous les musées correspondant aux critères sélectionnés, sous le format :  
  `Nom du musée, Département, Région`.

  - Cliquez sur un musée pour afficher sa **carte d'identité** détaillée, qui fournit des informations complètes sur l'établissement.
  - Dans la carte d'identité, chaque musée dispose d'un **lien URL cliquable** menant directement à son site officiel (si disponible).
  - Cette fonctionnalité permet d'explorer rapidement les musées filtrés, d'accéder à leurs coordonnées et d'obtenir des détails en un seul clic.

### B - Rapport

![---](ressources/image/rainbow.png)

#### 1 - Parametre pour le rapport

Pour garantir que le rapport répond parfaitement aux besoins de l'utilisateur, le menu de personnalisation offre une flexibilité en permettant de sélectionner les rubriques à inclure dans le rapport via des cases à cocher. Les options disponibles incluent :

- **Âge des musées** : Affiche l'âge moyen des musées sélectionnés, basé sur leur année de création.
- **Nombre de musées par domaine thématique** : Présente une répartition des musées selon leurs domaines thématiques.
- **Nombre de musées par région** : Fournit une analyse des musées regroupés par région géographique.
- **Graphique Domaine thématique** : Affiche la répartition des musées selon leurs domaines thématiques sélectionnés.
- **Graphique Critères de sélection** : Visualise le nombre de musées correspondant à chaque critère appliqué (région, département, etc.).
- **Graphique Âge des musées** : Présente la distribution des musées en fonction de leur année de création, permettant d'analyser leur ancienneté.
- **Liste détaillée des musées** : Affiche une liste complète des musées avec leur nom officiel et un lien URL cliquable vers leur site web.

<div align="center">
    <img src="doc/images/Parametre_Rapport.png" alt="Parametre pour le rapport"/>
</div>

#### 2 - Visualisation du rapport

<!-- PREMIERE PAGE DU RAPPORT -->
<br>
<details>
  <summary>Première page du rapport</summary>
  <div align="center">
    <img src="doc/images/Rapport_1.png" alt="Page 1 du rapport"/>
  </div>
</details> 
<br>

Le rapport récapitule tous les musées avec leurs données détaillées, offrant une vue complète et organisée des informations pertinentes.

- **Date de génération du rapport** :  
  La date à laquelle le rapport a été généré est automatiquement incluse pour référence.

- **Critères de sélection appliqués** :

  - **Domaines thématiques sélectionnés** : Liste des thèmes choisis pour filtrer les musées.
  - **Régions sélectionnées** : Régions géographiques incluses dans la recherche.
  - **Départements sélectionnés** : Départements spécifiques pris en compte.

- **Nombre total de musées sélectionnés** :  
  Le total des musées correspondant aux critères appliqués.

- **Répartition des musées par domaine thématique** :  
  Une vue d'ensemble du nombre de musées pour chaque domaine thématique.

- **Répartition des musées par région** :  
  Une analyse du nombre de musées regroupés par région géographique.

- **Répartition des musées par département** :  
  Une ventilation des musées selon les départements sélectionnés.

- **Âge moyen des musées sélectionnés** :  
  Calcul de l'âge moyen des musées inclus dans la sélection, basé sur leur année de création.

<br>

<!-- DEUXIEME PAGE DU RAPPORT -->
<details>
  <summary>Deuxième page du rapport</summary>
  <div align="center">
    <img src="doc/images/Rapport_2.png" alt="Page 2 du rapport"/>
  </div>
</details>
<br>

Les trois diagrammes permettent une visualisation claire :

1. **Répartition des musées par année de création** :  
   Ce diagramme montre le nombre de musées créés au fil des années, offrant une perspective historique.

2. **Répartition des musées par domaine thématique** :  
   Visualisez la diversité des musées selon leurs domaines thématiques.

3. **Répartition des musées par critères de sélection** :  
   Analysez les musées correspondant aux critères personnalisés définis par l'utilisateur.

La liste des musées regroupe les résultats correspondant aux critères de recherche. Pour chaque musée, les informations suivantes sont affichées :

<br>

<!-- TROISIEME PAGE DU RAPPORT -->
<details>
  <summary>Troisième page du rapport</summary>
  <div align="center">
    <img src="doc/images/Rapport_3.png" alt="Page 3 du rapport"/>
  </div>
</details>
<br>

- **Nom officiel** : Le nom complet du musée.
- **Ville** : La localisation géographique du musée.
- **URL du site web** : Un lien cliquable vers le site officiel du musée, si disponible.

> [!WARNING]
> Actuellement, le rapport s'affiche correctement uniquement avec Mozilla Firefox. Les navigateurs basés sur Chromium, tels que Google Chrome ou Microsoft Edge, présentent des problèmes d'affichage pour le diagramme. Nous recommandons donc d'utiliser Mozilla Firefox pour une expérience optimale.

<!-- FONCTIONNALITES SUPPLEMENTAIRES -->

## III - Fonctionnalités supplémentaires

### A - Personnalisation de l'interface graphique :

![---](ressources/image/rainbow.png)

- **Ajout de couleurs variées pour l'arrière-plan** :

- **Boutons personnalisés** :

  ![Bouton](doc/gifs/JBouton.gif)

  - Remplacement des `JButton` standards par des versions personnalisées avec des formes et couleurs spécifiques, ainsi qu'un espacement ajusté entre les boutons.
  - Effet visuel : changement de couleur des boutons lorsque la souris survole la zone.
  - Changement de couleur en rouge lors d'un clic sur un bouton.
  - Animation pour les trois boutons de sélection du "type de graphique" : lorsqu'un bouton est cliqué, il devient plus foncé tandis que les autres reviennent à leur état par défaut.

  ![ToggleButton](doc/gifs/ToggleButton.gif)

  - Animation du bouton `JToggleButton` "Musées protégés", avec un changement de couleur dynamique (vert à rouge) et inversement.

  <br>

- **Composants personnalisés** :

  ![JComboBox](doc/gifs/JComboBox.gif)

  - Remplacement des `JComboBox` standards par des versions personnalisées avec des formes et couleurs adaptées.
  - Personnalisation de la `ScrollBar` pour une apparence unique (couleur et forme).
  - Remplacement du `ToggleButton` pour une apparence personnaliser (forme, animation).

    ![JCheckBox](doc/gifs/JCheckBox.gif)

  - Remplacement du `CheckBox` pour changer l'apparence par défaut (taille, couleur, forme)

    ![Barre de recherche](doc/gifs/BarreRecherche.gif)

- **Utilisation d'une barre de recherche** :  
   La barre de recherche intégrée permet de filtrer dynamiquement les critères disponibles (domaines thématiques, départements, régions, villes) dès la saisie de texte. Grâce à l'autocomplétion et à la mise à jour instantanée des résultats, l'utilisateur peut rapidement trouver et sélectionner les options pertinentes sans parcourir de longues listes. Cette fonctionnalité améliore considérablement l'expérience utilisateur en rendant la recherche plus rapide, intuitive et efficace.

### B - Critères de filtrage avancés

![---](ressources/image/rainbow.png)

- Ajout de critères comme les musées protégés et ville pour une recherche plus précise dans la section droite.

### C - Triage de la listes musées

![---](ressources/image/rainbow.png)

<div align="center">
    <img src="doc/gifs/Liste_musee.gif" alt="Liste des musées"/>
</div>

La liste des musées peut être triée selon trois critères principaux :

1. **Tri par le nom officiel du musée** :  
   Les musées sont classés par ordre alphabétique en fonction de leur nom officiel.

2. **Tri par région** :  
   Les musées sont regroupés et triés par région géographique, facilitant la recherche par zone.

3. **Tri par département** :  
   Les musées sont organisés par département, permettant une exploration plus locale.

Ces options de tri offrent un éventail de choix pour naviguer dans la liste des musées et trouver rapidement les informations souhaitées.

### D - Gestion des erreurs

![---](ressources/image/rainbow.png)

#### 1 - Journaux et Fenêtres d'Alerte

- **Journaux détaillés** : Toutes les erreurs sont enregistrées dans des fichiers journaux pour faciliter le débogage. Ces fichiers sont situés dans le dossier `data\erreur` et suivent une convention de nommage explicite : `log_erreur_<Mois>_<Jour>.log`. Par exemple, un fichier généré le 25 mars sera nommé `log_erreur_03_25.log`.

Chaque fichier journal est structuré de la même manière pour une lecture et une analyse simplifiées :

1. **Niveau de gravité** : Indique la sévérité de l'erreur (par exemple, `CRITIQUE` dans l'exemple ci-dessous).
2. **Message descriptif** : Fournit des informations claires sur l'erreur et des pistes pour la résoudre, incluant la classe et le fichier concernés.
3. **Horodatage** : Affiche la date et l'heure précises de l'erreur.
4. **Exception levée** : Contient le type d'exception et son message associé.
5. **Trace de la pile** : Fournit un pavé détaillé des appels de méthode ayant conduit à l'erreur pour faciliter l'identification de la source du problème.

<br>
<details>
<summary>Exemple de message d'erreurs dans le fichier "log_erreur_04_29" :</summary>
<pre>
--------------------------------------------------
CRITIQUE : Vérifiez votre connexion réseau ou l'accessibilité du site. dans class src.fr.univrennes.istic.l2gen.service.gestion.Traitements
[2025-04-29 10:29:15] java.io.IOException: Erreur lors de l'envoi de la requête HTTP à l'URL
	at src.fr.univrennes.istic.l2gen.service.gestion.Traitements.checkWebSite(Traitements.java:754)
	at src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelCarteIdentite.jTextLabelSiteWeb(PanelCarteIdentite.java:237)
	at src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelCarteIdentite.initialisation(PanelCarteIdentite.java:131)
	at src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelCarteIdentite.<init>(PanelCarteIdentite.java:92)
	at src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelResultat$TexteBouton$1.mouseClicked(PanelResultat.java:324)
	at java.desktop/java.awt.Component.processMouseEvent(Component.java:6629)
	at java.desktop/javax.swing.JComponent.processMouseEvent(JComponent.java:3389)
	at java.desktop/java.awt.Component.processEvent(Component.java:6391)
	at java.desktop/java.awt.Container.processEvent(Container.java:2266)
	at java.desktop/java.awt.Component.dispatchEventImpl(Component.java:5001)
	at java.desktop/java.awt.Container.dispatchEventImpl(Container.java:2324)
	at java.desktop/java.awt.Component.dispatchEvent(Component.java:4833)
	at java.desktop/java.awt.LightweightDispatcher.retargetMouseEvent(Container.java:4948)
	at java.desktop/java.awt.LightweightDispatcher.processMouseEvent(Container.java:4584)
	at java.desktop/java.awt.LightweightDispatcher.dispatchEvent(Container.java:4516)
	at java.desktop/java.awt.Container.dispatchEventImpl(Container.java:2310)
	at java.desktop/java.awt.Window.dispatchEventImpl(Window.java:2780)
	at java.desktop/java.awt.Component.dispatchEvent(Component.java:4833)
	at java.desktop/java.awt.EventQueue.dispatchEventImpl(EventQueue.java:773)
	at java.desktop/java.awt.EventQueue$4.run(EventQueue.java:722)
	at java.desktop/java.awt.EventQueue$4.run(EventQueue.java:716)
	at java.base/java.security.AccessController.doPrivileged(AccessController.java:399)
	at java.base/java.security.ProtectionDomain$JavaSecurityAccessImpl.doIntersectionPrivilege(ProtectionDomain.java:86)
	at java.base/java.security.ProtectionDomain$JavaSecurityAccessImpl.doIntersectionPrivilege(ProtectionDomain.java:97)
	at java.desktop/java.awt.EventQueue$5.run(EventQueue.java:746)
	at java.desktop/java.awt.EventQueue$5.run(EventQueue.java:744)
	at java.base/java.security.AccessController.doPrivileged(AccessController.java:399)
	at java.base/java.security.ProtectionDomain$JavaSecurityAccessImpl.doIntersectionPrivilege(ProtectionDomain.java:86)
	at java.desktop/java.awt.EventQueue.dispatchEvent(EventQueue.java:743)
	at src.fr.univrennes.istic.l2gen.exceptions.TraitementsExceptions$SafeEventQueue.dispatchEvent(TraitementsExceptions.java:263)
	at java.desktop/java.awt.EventDispatchThread.pumpOneEventForFilters(EventDispatchThread.java:203)
	at java.desktop/java.awt.EventDispatchThread.pumpEventsForFilter(EventDispatchThread.java:124)
	at java.desktop/java.awt.EventDispatchThread.pumpEventsForHierarchy(EventDispatchThread.java:113)
	at java.desktop/java.awt.EventDispatchThread.pumpEvents(EventDispatchThread.java:109)
	at java.desktop/java.awt.EventDispatchThread.pumpEvents(EventDispatchThread.java:101)
	at java.desktop/java.awt.EventDispatchThread.run(EventDispatchThread.java:90)
--------------------------------------------------
</pre>
</details>
<br>
<br>

<div align="center">
  <img src="doc/gifs/Message_Erreur.gif" alt="Message d'erreur"/>
</div>

<br>

- **Fenêtres graphiques** : Les erreurs sont affichées dans des fenêtres `JOptionPane` tous en respectant le style graphique de l'application.

<br>

#### 2 - Classification des Erreurs et Actions Associées

Les erreurs sont classées en trois catégories principales, chacune avec des actions spécifiques en fonction de leur gravité :

1. **_Erreur Fonctionnelle_** :

   - **Description** : Erreurs dues à une mauvaise saisie ou une action incorrecte de l'utilisateur.
   - **Exemple** :
     > Saisie d'un critère de recherche invalide.
   - **Action** : Affichage d'un message d'erreur clair et informatif.

<br>
<details>
<summary>Exemple de message d'erreur Fonctionnelle</summary>
<div>
  <img src="doc/images/Erreur_Fonctionnelle.png" alt="Message d'erreur Fonctionnelle"/>
</div>
</details>
<br>

2. **_Erreur Critique_** :

   - **Description** : Erreurs liées au traitement des données, comme une incohérence dans les fichiers ou une opération non valide.
   - **Exemple** :
     > Échec de la conversion d'un fichier JSON en CSV.
   - **Actions** :
     - Enregistrement de l'erreur dans le journal.
     - Affichage d'un message d'erreur critique pour informer l'utilisateur.

<br>
<details>
<summary>Exemple de message d'erreur Critique</summary>
<div>
  <img src="doc/images/Erreur_Critique.png" alt="Message d'erreur Critique"/>
</div>
</details>
<br>

3. **_Erreur Fatale_** :
   - **Description** : Erreurs graves empêchant l'application de fonctionner correctement.
   - **Exemple** :
     > Fichier de configuration manquant ou corrompu.
   - **Actions** :
     - Enregistrement de l'erreur dans le journal.
     - Affichage d'un message d'erreur fatal pour l'utilisateur.
     - Arrêt immédiat de l'application pour éviter des comportements imprévisibles.

<br>
<details>
<summary>Exemple de message d'erreur Fatale</summary>
<div>
  <img src="doc/images/Erreur_Fatale.png" alt="Message d'erreur Fatale"/>
</div>
</details>
<br>

### E - Carte d'identité des musées

![---](ressources/image/rainbow.png)

<div align="center">
  <img src="doc/images/Carte_identite.png" alt="Carte Identité"/>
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

<br>
<div>
  <img src="doc/images/Site_web_indisponible.png" alt="Site web indisponible"/>
</div>

- **Bouton "Site Web"** :  
  Ce bouton permet d'accéder directement au site officiel du musée. Lors du chargement de la carte d'identité, le programme vérifie automatiquement la disponibilité du site web. Si le site est inaccessible, le bouton changera son texte pour en informer l'utilisateur. Notez que cette vérification peut entraîner un léger délai lors du chargement de la fenêtre.

- **Bouton "Voir sur la carte"** :  
  Ce bouton permet d'ouvrir Google Maps directement à l'emplacement du musée en utilisant les coordonnées GPS fournies. Cela facilite la planification de votre visite.

- **Bouton "Quitter"** :  
  Ce bouton permet de fermer la fenêtre de la carte d'identité du musée rapidement et simplement.

> [!TIP]
> La carte d'identité peut également être fermée en cliquant une seconde fois sur le musée sélectionné.

### F - Compatibilité

![---](ressources/image/rainbow.png)

| **Système d'exploitation** | **Très bonne** | **Moyenne** | **Faible** |
| -------------------------- | -------------- | ----------- | ---------- |
| **Windows 11**             | ✔️             | ☐           | ☐          |
| **Arch Linux Plasma 11**   | ☐              | ☐           | ✔️         |
| **Ubuntu**                 | ☐              | ✔️          | ☐          |
| **Hyprland on Arch Linux** | ☐              | ✔️          | ☐          |
| **MacOS**                  | ✔️             | ☐           | ☐          |
| **Fedora**                 | ✔️             | ☐           | ☐          |

> [!NOTE]
> Afin d'assurer une compatibilité optimale avec Windows et d'éviter les problèmes liés aux caractères spéciaux, tous les accents ont été supprimés dans les graphiques et les rapports générés à partir de la base de données. De plus, l'encodage UTF-8 est systématiquement appliqué lors de l'écriture des fichiers pour garantir une prise en charge correcte des caractères sur toutes les plateformes.

> [!WARNING]
> Actuellement, la meilleure version d'OS pour une expérience sans bug est Windows 11. La compatibilité n'est pas encore parfaite. Des tests approfondis, réalisés par des experts dans ce domaine, seraient nécessaires pour garantir une expérience utilisateur optimale sur tous les systèmes d'exploitation.

### G - Autres Fonctionnalités

![---](ressources/image/rainbow.png)

- **Ajout d'une icône pour l'application** :  
  Une icône personnalisée a été ajoutée pour représenter l'application.

- **Centrage de l'application** :  
  L'application s'ouvre désormais automatiquement au centre de l'écran.

- **Régénération automatique de la base de données** :  
  En cas de suppression du fichier `musees.csv`, celui-ci est automatiquement régénéré à partir `musee-de-france-base-musee.json`.

- **Importation automatique du fichier JSON** :  
  Si le fichier `musee-de-france-base-musee.json` est manquant lors du lancement de l'application, celui-ci sera automatiquement importé et ajouté au projet. Cette fonctionnalité garantit que la base de données des musées reste toujours disponible, même en cas de suppression ou de déplacement accidentel du fichier source.

- **Génération du rapport en PDF** :  
  À la fin du rapport, une option "Export to PDF" est disponible. En cliquant sur ce bouton, vous pouvez générer une version PDF du rapport.

- **Correction de la base de données** :  
  Nous avons constaté des erreurs de saisie dans le fichier `musee-de-france-base-musee.json`. Ces erreurs sont automatiquement corrigées dans le fichier `musees.csv` grâce à des traitements effectués dans la classe `Traitement.java`. Les corrections incluent :

  - **Harmonisation des mots** : Mise en majuscule des mots pour uniformiser les données.
  - **Suppression des doublons** : Élimination des incohérences telles que "Océanie/OCéanie" ou "Beaux-Arts/Beaux-arts".

- **Amélioration de la présentation dans les JComboBox** :

  - **Ordre alphabétique** : Les éléments affichés dans les `JComboBox` sont désormais triés par ordre alphabétique, facilitant la recherche et la sélection des options.
  - **Découpage des domaines thématiques multiples** : Les musées ayant plusieurs domaines thématiques voient désormais ces derniers séparés et affichés individuellement dans les `JComboBox`. Cela permet une meilleure lisibilité et une sélection plus précise des critères.

- **Bouton Help** :
  Un bouton dédié dans l'application permet de générer et d’ouvrir automatiquement une version HTML du présent README. Ce fichier, nommé `readme.html`, est accessible hors connexion et offre une consultation facilitée de la documentation, même sans accès à Internet.

- **Détection automatique du système d'exploitation pour lancer Firefox** :
  L'application détecte automatiquement le système d'exploitation utilisé (Windows, macOS ou Linux) afin de lancer Mozilla Firefox pour l'affichage du rapport. Si Firefox n'est pas installé ou détecté, le navigateur web par défaut de l'ordinateur est lancé.

  > [!TIP]
  > Cette détection automatique permet d'assurer la compatibilité du rapport avec le navigateur recommandé, sans intervention manuelle de l'utilisateur. Cela permet d'éviter des bugs graphiques des diagrammes.

<!-- BIBLIOTHEQUES UTILISEES -->

## IV - Bibliothèques utilisées

### A - Conversion JSON vers CSV

![---](ressources/image/rainbow.png)

- [json-20210307.jar](https://jar-download.com/artifacts/org.json/json/20210307/source-code) : Utilisée pour créer un tableau JSON et le convertir en fichier CSV.

### B - Génération de diagrammes au format SVG

![---](ressources/image/rainbow.png)

- [flatlaf-3.5.4.jar](https://mvnrepository.com/artifact/com.formdev/flatlaf) : Fournit un thème moderne, élégant et personnalisable pour l'interface graphique Java Swing, assurant une expérience utilisateur cohérente sur tous les systèmes d'exploitation.
- [flatlaf-extras-3.5.4.jar](https://github.com/JFormDesigner/FlatLaf) : Propose des extensions et utilitaires supplémentaires pour FlatLaf, facilitant la personnalisation avancée de l'apparence de l'application.
- [batik-all-1.19.jar](https://mvnrepository.com/artifact/org.apache.xmlgraphics/batik-all/1.19) : Bibliothèque complète pour la gestion, la génération et le rendu de graphiques vectoriels SVG, utilisée pour afficher dynamiquement les diagrammes dans l'application.
- [batik-svg-dom-1.19.jar](https://xmlgraphics.apache.org/batik/) : Fournit un modèle objet de document (DOM) spécifique au SVG, permettant la manipulation et l'intégration avancée de graphiques SVG dans l'interface.
- [xml-apis-1.4.01.jar](https://mvnrepository.com/artifact/xml-apis/xml-apis/1.4.01) : Offre les interfaces standard pour le traitement des fichiers XML, nécessaires au bon fonctionnement des bibliothèques de gestion SVG.
- [xml-apis-ext-1.3.04.jar](https://mvnrepository.com/artifact/xml-apis/xml-apis-ext/1.3.04) : Extensions complémentaires pour la gestion avancée des API XML, améliorant la compatibilité et la robustesse du traitement SVG.
- [xmlgraphics-commons-2.11.jar](https://github.com/apache/xmlgraphics-commons) : Fournit des utilitaires partagés pour les bibliothèques de traitement graphique XML, assurant la cohérence et la performance lors de la génération des diagrammes SVG.

### C - Tests unitaires

![---](ressources/image/rainbow.png)

- [junit-4.13.2.jar](https://mvnrepository.com/artifact/junit/junit/4.13.2) : Utilisée pour les tests unitaires afin d'assurer la fiabilité du code.
- [hamcrest-core-1.3.jar](https://mvnrepository.com/artifact/org.hamcrest/hamcrest-core/1.3) : Permet de formuler des assertions de manière claire et expressive

### D - Génération des diagrammes

<!-- l'image d'origine de l'arc-en-ciel vient de cette personne -->

![-](https://raw.githubusercontent.com/andreasbm/readme/master/assets/lines/rainbow.png)

- [L2GEN.jar](https://gitlab2.istic.univ-rennes1.fr/equiniou/L2GENND) : Bibliothèque dédiée à la création des trois types de diagrammes (camembert, barres horizontales, barres verticales).

<!-- CONTRIBUTION -->

## V - Contribution

<!-- TABLEAU DES CONTRIBUTEURS-->
<div align="center">
  <table>
  <!-- Création d'un tableau avec 6 cases -->
    <td align="center">
      <a href="https://gitlab2.istic.univ-rennes1.fr/equiniou">
      <!-- Redirection vers le profil de la personne lors d'un clique sur les composant compris dans l'encapsulation -->
        <img src="doc/images/profil/Ewen.jpg" width="100px;" alt="Ewen Quiniou"/><br/>
        <sub><b>Ewen Quiniou</b></sub>
        <br>
        <sub><em>Product Owner</em></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://gitlab2.istic.univ-rennes1.fr/gabsalaun">
        <!-- Image défini à 100 pixel sur 100 pixel -->
        <img src="https://avatars.githubusercontent.com/u/00000002?v=4" width="100px;" alt="Gabriel Salaün"/><br/>
        <sub><b>Gabriel Salaün</b></sub>
        <br>
        <sub><em>Scrum Master</em></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://gitlab2.istic.univ-rennes1.fr/jvautrain">
        <img src="doc/images/profil/Jolan.png" width="100px;" alt="Jolan Vautrain"/><br/>
        <sub><b>Jolan Vautrain</b></sub>
        <br>
        <sub><em>Développeur</em></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://gitlab2.istic.univ-rennes1.fr/lalucas">
        <img src="https://avatars.githubusercontent.com/u/00000006?v=4" width="100px;" alt="Lalo Lucas"/><br/>
        <sub><b>Lalo Lucas</b></sub>
        <br>
        <sub><em>Développeur</em></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://gitlab2.istic.univ-rennes1.fr/vmariette">
        <img src="https://avatars.githubusercontent.com/u/00000007?v=4" width="100px;" alt="Valentin Mariette"/><br/>
        <sub><b>Valentin Mariette</b></sub>
        <br>
        <sub><em>Développeur</em></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://gitlab2.istic.univ-rennes1.fr/pielecoz">
        <img src="https://avatars.githubusercontent.com/u/00000003?v=4" width="100px;" alt="Pierre Lecoz"/><br/>
        <sub><b>Pierre Lecoz</b></sub>
        <br>
        <sub><em>Développeur</em></sub>
      </a>
    </td>
  </table>
</div>

<br>

Pour toute question ou suggestion, vous pouvez consulter les adresses e-mail des membres de l'équipe dans le fichier. [CONTRIBUTING.md →](CONTRIBUTING.md)

Nous avons également bénéficié de l'expertise d'un conseiller en design graphique, Labello, qui nous a apporté des recommandations précieuses sur la conception visuelle de l'interface utilisateur. Ses conseils ont porté sur des aspects tels que le choix des couleurs, l'alignement des éléments graphiques, la taille des polices et les choix artistiques globaux. Il est important de noter que son rôle s'est limité à des conseils artistiques et qu'il n'a en aucun cas contribué au développement ou à l'écriture du code source du projet.

<br>

> [!NOTE]
> Nous rappelons que les images proviennent d'internet et ne correspondent pas à notre aspect.

<!-- A PROPOS -->

## VI - Remarques

Si vous rencontrez des difficultés lors de l'utilisation de l'application, voici quelques étapes pour vous aider à résoudre les problèmes :

<br>
<details>
<summary> Les étapes à suivre </summary>

1. **Consultez les journaux d'erreurs** :  
   Les journaux d'erreurs sont disponibles dans le dossier `data/erreur`. Ils contiennent des informations détaillées sur les erreurs rencontrées, ce qui peut vous aider à identifier et résoudre les problèmes.

2. **Vérifiez la configuration de votre environnement** :  
   Assurez-vous que votre environnement est correctement configuré, notamment :

- **Version de Java** : Utilisez une version compatible avec l'application.
- **Encodage UTF-8** : Vérifiez que l'encodage des fichiers est bien en UTF-8.
- **Dépendances** : Assurez-vous que toutes les bibliothèques nécessaires sont correctement installées.

3. **Référez-vous à la documentation** :  
   Une documentation complète est incluse dans le projet. Vous pouvez la trouver dans le dossier `doc/javadoc` ou en cliquant [ici](doc/javadoc/index.html). Elle contient des explications détaillées sur les fonctionnalités et l'utilisation de l'application.

Pour toute question ou assistance supplémentaire, nous vous invitons à consulter attentivement la documentation Javadoc incluse dans le projet.

</details>
<br>

> [!IMPORTANT]
> N'oubliez pas de consulter la documentation pour une meilleure compréhension des fonctionnalités et une résolution efficace des problèmes, pensez et appliquez le RTFM ("Read The Fine Manual"). De plus un bouton d'aide est également disponible sur l'interface graphique.

<div align="center">
  <a href="#sommaire">
    <sub>↑ Retour en haut ↑</sub>
  </a>
</div>
