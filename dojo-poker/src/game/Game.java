package game;

import java.util.Objects;


/**
 * La classe Game représente une partie de poker entre deux joueurs (hand1 et hand2).
 *
 * Son rôle est de :
 *  - stocker les deux mains en jeu (chaque main = 5 cartes)
 *  - convertir une saisie texte en véritable main de poker ("10Co VCa 5Tr" → Hand)
 *  - évaluer les deux mains pour déterminer la main gagnante
 *  - gérer les égalités en comparant les cartes hautes
 *
 * Game coordonne la comparaison entre deux mains de poker à l’aide de HandEvaluator et HandComparator.
 */

public class Game {

    private Hand hand1;
    private Hand hand2;

    public Game() {
        this.hand1 = new Hand();
        this.hand2 = new Hand();
    }

    public Game(Hand hand1, Hand hand2) {
        this.hand1 = hand1;
        this.hand2 = hand2;
    }

    public Hand getHand1() {
        return hand1;
    }

    public Hand getHand2() {
        return hand2;
    }


    /**
     * Traduit une chaîne de caractères en main de poker.
     * Exemple : "2Tr 10Co VCa ACo 5Pi"
     */
    public Hand stringToHand(String main) {
        Hand hand = new Hand();
        String[] cards = main.trim().split("\\s+"); // séparation par espace(s)

        for (String cardStr : cards) {
            int value;
            String color;

            if (cardStr.startsWith("10")) {
                // Cas particulier du "10"
                value = 10;
                color = cardStr.substring(2);
            } else {
                // Récupère la première lettre pour vérifier si c'est une carte spéciale
                char valChar = cardStr.charAt(0);

                // Essaie de trouver une valeur spéciale (V, D, R, A)
                int specialValue = SpecialCardValues.charToInt(valChar);

                // Si non trouvé, c’est une valeur numérique (2–9).
                value = (specialValue != -1) ? specialValue : Character.getNumericValue(valChar);

                // La couleur commence après le premier caractère
                color = cardStr.substring(1);
            }

            hand.addCard(new Card(value, color));
        }

        return hand;
    }



    /** Compare les deux mains et renvoie une chaîne indiquant le gagnant. */
    public String getWinningCombination() {
        HandComparator comparator = new HandComparator();
        HandEvaluator evaluator = new HandEvaluator();

        evaluator.evaluate(hand1);
        evaluator.evaluate(hand2);

        int rank1 = hand1.getRank();
        int rank2 = hand2.getRank();

        int result = comparator.compare(hand1, hand2);

        if (result > 0) {
            return "La main 1 gagne avec " + HandRank.rankFromScore(rank1).getDescription();
        } else if (result < 0) {
            return "La main 2 gagne avec " + HandRank.rankFromScore(rank2).getDescription();
        } else {
            return getHighCardWinner();
        }
    }

    /** Compare les cartes hautes si égalité */
    private String getHighCardWinner() {
        int max1 = hand1.getMax();
        int max2 = hand2.getMax();

        if (max1 > max2) return "Main 1 gagne avec la carte la plus haute " + max1;
        else if (max2 > max1) return "Main 2 gagne avec la carte la plus haute " + max2;
        else return "Égalité !";
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Game game = (Game) o;
        return hand1.equals(game.hand1) && hand2.equals(game.hand2);
    }



    @Override
    public int hashCode() {
        return Objects.hash(hand1, hand2);
    }

}
