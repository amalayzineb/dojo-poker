package game;


import java.util.Objects;

/**
 * Classe représentant une carte de jeu pour Dojo Poker.
 *
 * Chaque carte possède :
 *  Une couleur (color) sous forme de chaîne de caractère ; Trèfle, Carreau, Cœur, Pique (dénotée Tr, Ca, Co, Pi).
 *  Une valeur (value) parmi 2, 3, 4, 5, 6, 7, 8, 9, 10, V, D, R, A.
 */

public class Card {

    private String color;
    private int value;

    public Card(int value, String color) {
        this.value = value;
        this.color = color;
    }

    public String getColor() {
        return color;
    }
    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        String val;
        switch (value) {
            case 11: val = "V"; break;
            case 12: val = "D"; break;
            case 13: val = "R"; break;
            case 14: val = "A"; break;
            default: val = String.valueOf(value); break; //transforme l'entier en texte
        }
        return val + color;
    }


    /* Compare si deux cartes sont identiques */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Card card = (Card) o;
        return value == card.value && color.equalsIgnoreCase(card.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value, color);
    }

}
