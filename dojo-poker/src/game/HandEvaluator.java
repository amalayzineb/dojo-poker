package game;

import java.util.ArrayList;


/**
 * Classe responsable de l'évaluation d'une main de poker.
 *
 * Chaque méthode détecte une combinaison spécifique et peut mettre à jour
 * le rang (score) de la main si cette combinaison est effectivement trouvée.
 * Le rang est calculé à partir du score de base additionné à la valeur
 * de la carte dominante (ex : PAIR + 8 = 208).
 *
 * L'ordre des critères est celui du poker classique :
 * Royal Flush > Straight Flush > Carré > Full > Flush > Straight > Brelan > Double Paire > Paire > Carte haute
 *
 */


public class HandEvaluator {

   /**
    *  Evalue la main et met à jour son rang en fonction de la meilleure combinaison
    *  @param hand la main à évaluer
    */
    public void evaluate(Hand hand) {
        // le rang est mis à jour dans ces sous-méthodes si nécéssaire.
        if (hasRoyalStraightFlush(hand)
                || hasStraightFlush(hand)
                || hasFourOfAKind(hand)
                || hasFull(hand)
                || hasFlush(hand)
                || hasStraight(hand)
                || hasBrelan(hand)
                || hasTwoPairs(hand)
                || hasPair(hand));
        // si aucune combinaison : carte la plus haute
        else hand.setRank(HandRank.HIGH_CARD.getScore()+hand.getMax());
    }


    /**
     * Compte le nombre d'occurrences d'une valeur dans la main.
     */
    private int countValue(Hand hand, int value) {
        int cpt = 0;
        for (Card c : hand.getCards()) {
            if (c.getValue() == value) cpt++;
        }
        return cpt;
    }



/* Les combinaisons avec changement de score */

    //Paire
    public boolean hasPair(Hand hand) {
        for (Card c : hand.getCards()) {
            int cpt = countValue(hand, c.getValue());
            if (cpt == 2) {
                hand.setRank(HandRank.PAIR.getScore() + c.getValue());
                return true;
            }
        }
        return false;
    }

    //Deux paires
    public boolean hasTwoPairs(Hand hand) {
        ArrayList<Integer> pairs = hand.getPairValues();
        if (pairs.size() == 2){
            hand.setRank(HandRank.TWO_PAIR.getScore()+pairs.get(0)+pairs.get(1));
            return true;
        }
        return false;
    }

    //Brelan
    public boolean hasBrelan(Hand hand) {
        for (Card c : hand.getCards()) {
            int cpt = countValue(hand, c.getValue());
            if (cpt == 3) {
                hand.setRank(HandRank.BRELAN.getScore() + c.getValue());
                return true;
            }
        }
        return false;
    }

    // Carré
    public boolean hasFourOfAKind(Hand hand) {
        for (Card c : hand.getCards()) {
            int cpt = countValue(hand, c.getValue());
            if (cpt == 4) {
                hand.setRank(HandRank.FOUR_OF_A_KIND.getScore() + c.getValue());
                return true;
            }
        }
        return false;
    }



/* Les détections de suite et couleur */

    //Détecte une suite (dans l'ordre), sans mettre à jour le score.
    private boolean isStraight(Hand hand) {
        ArrayList<Integer> values = new ArrayList<>();
        //ajout des valeurs sans doublons
        for (Card c : hand.getCards()) {
            if (!values.contains(c.getValue())) values.add(c.getValue());
        }
        if (values.size() != 5) return false;
        // tri des valeurs
        for (int i = 0; i < values.size(); i++) {
            for (int j = i + 1; j < values.size(); j++) {
                if (values.get(j) < values.get(i)) {
                    int tmp = values.get(i);
                    values.set(i, values.get(j));
                    values.set(j, tmp);
                }
            }
        }
        // vérifie une suite normale (ex: 5-6-7-8-9)
        boolean normal = true;
        for (int i = 1; i < 5; i++) {
            if (values.get(i) != values.get(i - 1) + 1) {
                normal = false;
                break;
            }
        }
        if (normal) return true;
        // cas particulier A-2-3-4-5 → values = [2,3,4,5,14]
        return values.contains(14)
                && values.contains(2)
                && values.contains(3)
                && values.contains(4)
                && values.contains(5);
    }


    //Détecte une flush (toutes de meme couleur), sans mettre à jour le score.
    private boolean isFlush(Hand hand) {
        ArrayList<Card> cards = hand.getCards();
        String color = cards.get(0).getColor();
        for (Card c : cards) {
            if (!c.getColor().equals(color)) return false;
        }
        return true;
    }




    /* Les combinaisons avec changement de score */

    //Straight
    public boolean hasStraight(Hand hand) {
        if (!isStraight(hand)) return false;

        ArrayList<Integer> values = new ArrayList<>();
        for (Card c : hand.getCards()) {
            int v = c.getValue();
            if (!values.contains(v)) values.add(v);
        }
        // Cas particulier du As : (A-2-3-4-5)
        if (values.contains(14) && values.contains(2) && values.contains(3) && values.contains(4) && values.contains(5)) {
            if (hand.getRank() < HandRank.STRAIGHT.getScore())
                hand.setRank(HandRank.STRAIGHT.getScore() + 5);
            return true;
        }
        // Suite normale : high card = max
        int high = 0;
        for (int v : values) {
            if (v > high) high = v;
        }
        if (hand.getRank() < HandRank.STRAIGHT.getScore())
            hand.setRank(HandRank.STRAIGHT.getScore() + high);
        return true;
    }


   //Flush
    public boolean hasFlush(Hand hand) {
        if (!isFlush(hand)) return false;

        if (hand.getRank() < HandRank.FLUSH.getScore())
            hand.setRank(HandRank.FLUSH.getScore() + hand.getMax());

        return true;
    }



    // Quinte flush : flush + straight
    public boolean hasStraightFlush(Hand hand) {
        if (isFlush(hand) && isStraight(hand)) {
            hand.setRank(HandRank.STRAIGHT_FLUSH.getScore() + hand.getMax());
            return true;
        }
        return false;
    }


    // Full : brelan + paire
    public boolean hasFull(Hand hand) {
        int brelanValue = hand.getBrelanValue();
        ArrayList<Integer> pairValues = hand.getPairValues();

        if (brelanValue == -1 || pairValues.isEmpty()) return false;

        // on cherche une paire différente du brelan
        for (Integer pairValue : pairValues) {
            if (!pairValue.equals(brelanValue)) {
                // Full détecté : on calcule le score
                hand.setRank(HandRank.FULL.getScore() + brelanValue*14 + pairValue);
                return true;
            }
        }
        return false; // pas de full
    }



    // Quinte flush royale : straight flush + valeurs 10,V,D,R,A
    public boolean hasRoyalStraightFlush(Hand hand) {

        if (isFlush(hand) && isStraight(hand)) {
            ArrayList<Integer> values = new ArrayList<>();
            for (Card c : hand.getCards()) {
                if (!values.contains(c.getValue()))
                    values.add(c.getValue());
            }

            // Trie les 5 cartes
            for (int i = 0; i < values.size(); i++) {
                for (int j = i + 1; j < values.size(); j++) {
                    if (values.get(j) < values.get(i)) {
                        int tmp = values.get(i);
                        values.set(i, values.get(j));
                        values.set(j, tmp);
                    }
                }
            }
            // Vérifie si la main va de 10 à As
            boolean isRoyal =
                    values.size() == 5 &&
                    values.get(0) == 10 &&
                    values.get(1) == 11 &&
                    values.get(2) == 12 &&
                    values.get(3) == 13 &&
                    values.get(4) == 14;

            if (isRoyal) {
                hand.setRank(HandRank.ROYAL_FLUSH.getScore());
                return true;
            }
        }
        return false;
    }




}


