package game;

/**
 * L’énumération SpecialCardValues représente les valeurs spéciales des cartes
 * dans un jeu de poker (V, D, R, A).
 */
public enum SpecialCardValues {

    V(11), // Valet
    D(12), // Dame
    R(13), // Roi
    A(14); //  As

    private final int value;

    SpecialCardValues(int value) {this.value = value;}

    public int getValue() {return value;}

    /**
     * Retourne la valeur numérique associée à un symbole spécial.
     * @param symbol 'V', 'D', 'R' ou 'A'
     * @return la valeur correspondante (11 à 14), ou -1 si non trouvé
     */
    public static int charToInt(char symbol) {
        for (SpecialCardValues scv : values()) {
            if (scv.name().charAt(0) == Character.toUpperCase(symbol)) {
                return scv.getValue();
            }
        }
        return -1;
    }

    @Override
    public String toString() {
        return name();
    }
}
