# First Project: Dojo Poker

## Description du projet

Comparer deux mains de poker saisies sur l’entrée standard, déterminer laquelle est la plus forte et afficher le résultat.

### Règles du poker utilisées
- Une main comprend **5 cartes** tirées d’un jeu standard de 52 cartes.
- Chaque carte a une **couleur** : Trèfle (Tr), Carreau (Ca), Cœur (Co), Pique (Pi).
- Chaque carte a une **valeur** : 2, 3, 4, 5, 6, 7, 8, 9, 10, Valet (V), Dame (D), Roi (R), As (A).
- Pour le calcul du score, toutes les couleurs ont le même niveau.

### Classement des mains (de la plus faible à la plus forte)
1. ***Plus haute carte*** : classée par la plus haute carte, puis la suivante si égalité.  
2. ***Paire*** : deux cartes de même valeur.  
3. ***Deux paires*** : deux paires différentes.  
4. ***Brelan*** : trois cartes de même valeur.  
5. ***Suite*** : cinq cartes consécutives.  
6. ***Couleur*** : cinq cartes de la même couleur.  
7. ***Full*** : brelan + paire.  
8. ***Carré*** : quatre cartes de même valeur.  
9. ***Quinte Flush*** : suite + couleur.
10. ***Quinte Flush Royale*** : Suite consécutive de 5 cartes : As, Roi, Dame, Valet, Dix d'une même couleur


## Organisation du projet

| Semaine | Objectif |
|----------|-----------|
| **S40** | Découpage du projet (Dojo part) |
| **S41** | *Pause (no course)* |
| **S42** | Début du code + versioning GitHub + suivi du log |
| **S43** | Tests unitaires + implémentation fiable avant toute release |
| **S44** | *BREAK* |
| **S45** | Tests / refactorisation / meilleures abstractions |
| **S46** | Finalisation du Dojo Poker ou extension vers “Poker complet” |
| **S47** | Évaluation : spécifications, versioning, tests, et soutenance |


## Technologies utilisées
- **Langage** : Java 21  
- **Tests unitaires** : JUnit 5  
- **IDE recommandé** : IntelliJ IDEA  
- **Versioning** : Git / GitHub  
