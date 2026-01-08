# ELECTRE I - Système d'Aide à la Décision

Application Java Swing pour l'analyse multicritère de décision utilisant la méthode ELECTRE I.

## 📋 Description

ELECTRE I (ELimination Et Choix Traduisant la REalité) est une méthode d'aide à la décision multicritère permettant de comparer et classer des alternatives selon plusieurs critères. Ce projet implémente cette méthode avec une interface graphique conviviale.

## ✨ Fonctionnalités

- **Configuration flexible** : Définition du nombre d'alternatives et de critères
- **Gestion des critères** : Support des critères de maximisation et minimisation avec pondération
- **Matrice de performances** : Saisie et modification des évaluations
- **Analyse ELECTRE I** : Calcul automatique avec matrices de concordance et discordance
- **Seuils personnalisables** : Configuration des seuils de concordance (c) et discordance (d)
- **Export des résultats** : Sauvegarde des rapports d'analyse au format texte
- **Interface intuitive** : Navigation par onglets avec formulaires clairs

## 🔧 Technologies

- **Langage** : Java 11
- **Interface** : Java Swing
- **IDE** : NetBeans
- **Build** : Apache Ant

## 📦 Installation

### Prérequis

- Java JDK 11 ou supérieur
- NetBeans IDE (recommandé) ou tout IDE Java compatible

### Étapes

1. Cloner le repository :
```bash
git clone https://github.com/votre-username/electre-i-decision-support.git
cd electre-i-decision-support
```

2. Ouvrir le projet dans NetBeans :
   - File → Open Project
   - Sélectionner le dossier du projet

3. Build et exécuter :
   - Clic droit sur le projet → Clean and Build
   - Clic droit sur le projet → Run

## 🚀 Utilisation

1. **Onglet Configuration** :
   - Saisir le nombre d'alternatives (N1)
   - Saisir le nombre de critères (N2)
   - Nommer les alternatives
   - Cliquer sur "Valider"

2. **Onglet Critères** :
   - Définir les noms des critères
   - Attribuer les poids
   - Choisir le type (Max/Min)
   - Valider la configuration

3. **Onglet Données** :
   - Remplir la matrice de performances
   - Saisir les seuils c et d
   - Calculer les résultats

4. **Onglet Résultats** :
   - Visualiser les matrices de concordance/discordance
   - Voir le graphe de surclassement
   - Consulter la classification finale
   - Exporter le rapport

## 📊 Exemple

```
Alternatives : A1, A2, A3
Critères : Prix (Poids: 0.4, Min), Qualité (Poids: 0.6, Max)
Seuils : c = 0.7, d = 0.3
```

## 🤝 Contribution

Les contributions sont les bienvenues ! N'hésitez pas à :

1. Fork le projet
2. Créer une branche (`git checkout -b feature/amelioration`)
3. Commit vos changements (`git commit -m 'Ajout fonctionnalité'`)
4. Push vers la branche (`git push origin feature/amelioration`)
5. Ouvrir une Pull Request

## 📝 Licence

Ce projet est sous licence libre pour usage académique et éducatif.

## 👤 Auteur

**Nabil**

## 📚 Références

- Roy, B. (1968). "Classement et choix en présence de points de vue multiples". RIRO.
- Méthode ELECTRE : [Documentation académique](https://en.wikipedia.org/wiki/ELECTRE)

## 🐛 Problèmes connus

Rapporter les bugs via l'onglet [Issues](https://github.com/votre-username/electre-i-decision-support/issues)

---

**Note** : Développé avec NetBeans IDE pour le cours de Système d'Aide à la Décision (SAD)
