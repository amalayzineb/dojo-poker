package game;


/**
 * Enumération représentant les différents rangs possibles d'une main au poker.
 * Chaque rang correspond à un "niveau de force" (par exemple : paire, brelan...),
 * et possède une valeur numérique de base pour permettre la comparaison entre mains.
 */

public enum HandRank {
    HIGH_CARD(100, "la plus haute carte"), // plus haute carte
    PAIR(200, " une paire"), // paire
    TWO_PAIR(300, "deux paires"), // deux paires
    BRELAN(400, "un brelan"), //brelan
    STRAIGHT(500, "une suite"), // suite
    FLUSH(600, "couleur"), //couleur
    FULL(700, "full"), // brelan+paire
    FOUR_OF_A_KIND(900, "carré"), // carré
    STRAIGHT_FLUSH(1000, "une quinte flush"), // quinte flush
    ROYAL_FLUSH(1100, "une quinte flush royale"); // quinte flush royale



    private final int score;
    private String description;

    HandRank(int score, String description) {
        this.score = score;
        this.description = description;
    }

    public int getScore() {
        return score;
    }
    public String getDescription() {
        return description;
    }


/**
 * Convertit un score numérique complet (ex: 207, 315, 402...)
 * en un objet HandRank correspondant à son type.
 * @param score le score entier de la main
 * @return le HandRank correspondant
 */
 public static HandRank rankFromScore(int score) {
        if (score >= 100 && score < 200) return HIGH_CARD;
        if (score >= 200 && score < 300) return PAIR;
        if (score >= 300 && score < 400) return TWO_PAIR;
        if (score >= 400 && score < 500) return BRELAN;
        if(score >= 500 && score < 600) return STRAIGHT;
        if(score >= 600 && score < 700) return FLUSH;
        if (score >= 700 && score < 900) return FULL;
        if(score >= 900 && score < 1000) return FOUR_OF_A_KIND;
        if (score >= 1000 && score < 1100) return STRAIGHT_FLUSH;
        if (score >= 1100) return ROYAL_FLUSH;
        else return HIGH_CARD;
    }

}
