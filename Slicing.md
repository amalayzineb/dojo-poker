 # Feuil1

|Définition| | | | | |Suivi| |
|---|---|---|---|---|---|---|---|
|Numéro|Titre de la slice (orienté métier)|Qui|Tests d'acceptation|Difficulté (F,PF)|Début|Fin|Test ?|
|1|Comparaison simple avec saisi et affichage du résultat.<br>Chaque main est composée d’une seule carte.<br>Chaque carte est définie uniquement par une valeur parmi : 2, 3, 4, 5, 6, 7, 8, 9, 10, V, D, R, A. Sans couleurs.<br>Le gagnant est celui avec la main(la carte) la plus forte.<br>On affiche simplement la main de chaque joueur puis le gagnant.| Zineb | vérifier que la valeur de la carte est correcte, vérifier la comparasion, vérifier que la carte la plus forte est celle avec la plus grande valeur, vérifier l'affichage |F|03/10|04/10| ok |
|2|2eme carte + paire.<br>ajout d’une carte -> la main contient désormais 2 cartes.<br>ajout du critère “paire”(= 2 de la main ont la même valeur. Deux mains qui contiennent une paire sont classées par la valeur des cartes formant la paire).<br>mise à jour de l’affichage pour afficher les 2 cartes et le gagnant.| Tagati | vérifier la règle "paire" en initialisant deux cartes identiques, vérifier la création de main de 2 cartes |F|17/10|27/10| ok|
|3|3eme carte + Brelan.<br>ajout d’une carte -> la main contient désormais 3 cartes.<br>ajout du critère Brelan: 3 cartes ont la même valeur. Deux mains qui contiennent un brelan sont classées par la valeur des 3 cartes.<br>mise à jour de l’affichage pour afficher les 3 cartes et le gagnant.| Tasnim | vérifier la règle "brelan" et la création de main de 3 cartes |PF|17/10|30/10|ok |
|4|verification de l'égalité et test de l'affichage.| Tagati | vérifier le cas d'égalité pour chaque condition de victoire (paire, brelan etc) |F |29/10 |30/10 | ok |
|5| Classe Game : récupérer toute la main en une string dans requestHand, puis méthode pour transformer string → main. | Tagati | vérifier la transformation string→Main, cohérence création cartes |PF|29/10|30/10|ok |
|6| Créer la classe HandEvaluator. Classe Hand : Retirer getPairs et getScore (déplacés dans HandEvaluator); et ajouter les 2 cartes.<br>Equals correct + méthode pour ordonner cartes.| Zineb | vérifier égalité deux mains, ordonnancement, structure propre |PF|30/10|31/10|ok|
|7|Création de HandRank enum :<br>HIGH_CARD(1), PAIR(2), BRELAN(3);  attribut score ; getter. | Zineb | vérifier accès score + cohérence valeurs |PF|30/10|31/10|ok|
|8|Créer HandEvaluator : hasPair, hasBrelan, evaluate(hand). Retourne HandRank correct.| Tasnim | vérifier evaluate, ordre logique, détection correcte |F|26/10|27/10|ok|
|9|Créer HandComparator :<br>Compare deux mains selon HandRank + égalités.| Zineb | vérifier comparaison rank, égalité, valeurs retour |PF|30/10|31/10|ok|
|10|HandComparator doit retourner des valeurs (pas System.out)| Tagati | vérifier retours cohérent |F|31/10|31/10|ok|
|11|Vérification globale + tests + affichage | nous 3 | tout tester (brelan, paire, égalité, etc.) |F|03/11|03/11|ok|
|12|Ajout du critère Deux Paires<br>Modifs HandEvaluator + Comparator + tests associés. |Tasnim | vérifier detection double paire + comparaison |F|01/11|01/11|ok|
|13|Affichage mis à jour pour 5 cartes après Deux Paires | Zineb | vérifier affichage complet main 5 cartes |F|02/11|02/11|ok|
|14|Ajout critère Carré (4 cartes identiques).<br>MAJ HandEvaluator + Comparator + tests. | Tagati | vérifier détection carré + classement correct |PF|03/11|03/11|ok|
|15|Ajout critère Couleur (5 cartes même couleur).<br>Classement par carte la plus haute. | Zineb | vérifier couleur |F|09/11|09/11|ok|
|16|Ajout critère Suite (5 cartes consécutives).<br>MAJ affichage + tests. | Tasnim | vérifier suite, valeurs consécutives, max correct |F|10/11|10/11|ok|
|17|Ajout Deck (gestion doublons) + Enum SpecialCardValues. | Tagati | vérifier détection doublons |PF|09/11|09/11|ok|
|18|Ajout critère Full (3 + 2).<br>Classement par la valeur du brelan. | Tagati | vérifier full + comparaison  |F|09/11|09/11|ok|
|19|Ajout critère Quinte Flush<br>Suite + Couleur. | Zineb | vérifier quinte flush, max correct  |F|09/11|09/11|ok|
|20|Ajout Quinte Flush Royale<br>(A,R,D,V,10 même couleur). | Tasnim | vérifier détection QFR + affichage  |PF|10/11|10/11|ok|
|21|Bilan final | nous 3 | valider consistence globale |F|14/11|14/11|ok|
