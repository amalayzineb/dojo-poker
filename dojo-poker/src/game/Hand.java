package game;

import  java.util.ArrayList;
import java.util.Objects;


/**
 * Classe représentant une main de cartes pour le jeu Dojo Poker.
 * Une main contient exactement 5 cartes tirées d'un seul jeu de 52 cartes.
 */

public class Hand {
    private ArrayList<Card> cards;
    private int rank;


    public Hand() {
        this.cards = new ArrayList<>();
        this.rank = 0;
    }

    public Hand(ArrayList<Card> cards) {
        this.cards = cards;
        this.rank = 0;
    }

    public Hand(Card card1, Card card2, Card card3, Card card4, Card card5) {
        this.cards = new ArrayList<>();
        this.cards.add(card1);
        this.cards.add(card2);
        this.cards.add(card3);
        this.cards.add(card4);
        this.cards.add(card5);
        this.rank = 0;
    }


    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public ArrayList<Card> getCards() {
        return cards;
    }

    public void addCard(Card card) {
        this.cards.add(card);
    }


    /* Retourne la plus grande valeur de la main. */
    public int getMax() {
        int max = 0;
        for (Card card : cards) {
            if (card.getValue() > max) {
                max = card.getValue();
            }
        }
        return max;
    }


    /**
     * Retourne toutes les paires de la main.
     * Chaque paire est représentée par un objet Hand contenant 2 cartes de mm valeur.
     * @return liste de paires (sous-mains de 2 cartes).
     */
    public ArrayList<Hand> getPairs() {
        ArrayList<Hand> pairs = new ArrayList<>();
        for (int i = 0; i < cards.size(); i++) {
            for (int j = i + 1; j < cards.size(); j++) {
                if (cards.get(i).getValue() == cards.get(j).getValue()) {
                    Hand hand = new Hand();
                    hand.addCard(cards.get(i));
                    hand.addCard(cards.get(j));
                    pairs.add(hand);
                }
            }
        }
        return pairs;
    }


    /**
     * Retourne la valeur numérique de chaque paire trouvée.
     * @return liste des valeurs des paires (peut être vide si aucune paire).
     */
    public ArrayList<Integer> getPairValues() {
        ArrayList<Integer> pairValues = new ArrayList<>();
        for (Hand pair : this.getPairs()) {
            int value = pair.getCards().get(0).getValue();
            pairValues.add(value);
        }
        return pairValues;
    }


    /**
     * Vérifie si la main contient un brelan (3 cartes de même valeur).
     * @return la valeur du brelan s’il existe, sinon -1.
     */
    public int getBrelanValue(){
        for (int i = 0; i < cards.size(); i++) {
            int cpt = 1;
            for (int j = i + 1; j < cards.size(); j++) {
                if (cards.get(i).getValue() == cards.get(j).getValue()) {
                    cpt++;
                }
            }
            if (cpt == 3) {
                return cards.get(i).getValue();
            }
        }
        return -1;
    }


    @Override
    public String toString() {
        return cards.toString();
    }


    /**
     * Vérifie si deux mains sont égales (mêmes cartes, peu importe l'ordre).
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Hand)) return false;
        Hand otherHand = (Hand) o;

        if (this.cards.size() != otherHand.cards.size()) return false;

        // Comparaison sans tenir compte de l’ordre
        return this.cards.containsAll(otherHand.cards)
                && otherHand.cards.containsAll(this.cards);
    }

    @Override
    public int hashCode() {
        // On calcule un hash indépendant de l’ordre
        return this.cards.stream()
                .mapToInt(Card::hashCode)
                .sum();
    }


}



