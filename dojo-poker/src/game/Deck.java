package game;

import java.util.ArrayList;
import java.util.List;


/**
 * La classe Deck représente le paquet complet de cartes utilisé dans le jeu de poker.
 *
 * Son rôle :
 *   - Créer les 52 cartes du jeu (de 2 à As, dans les 4 couleurs).
 *   - Permettre de retirer une carte lorsqu’un joueur l’utilise (grâce à drawCard()).
 *   - Éviter les doublons : une carte ne peut être utilisée qu’une seule fois dans une partie.
 */


public class Deck {

    private List<Card> cardsDeck;

    public Deck() {
        cardsDeck = new ArrayList<>();

        String[] couleurs = {"Tr", "Co", "Ca", "Pi"};

        // Valeurs numériques de 2 à 10
        for (String couleur : couleurs) {
            for (int val = 2; val <= 10; val++) {
                cardsDeck.add(new Card(val, couleur));
            }
            // Ajout des cartes spéciales via l'enum
            for (SpecialCardValues special : SpecialCardValues.values()) {
                cardsDeck.add(new Card(special.getValue(),  couleur));
            }
        }
    }

    public Deck(List<Card> cardsDeck) {
        this.cardsDeck = cardsDeck;
    }



    /**
     * Vérifie si la carte en paramètre est disponible dans le jeu de cartes et si oui, l'enlève
     * @param card
     * @return boolean, true si la carte est présenté false sinon
     */
    public boolean drawCard(Card card){
        if (cardsDeck.isEmpty()){
            return false;
        }
        if (cardsDeck.contains(card)){
            cardsDeck.remove(card);
            return true;
        }
        return false;
    }

    public List<Card> getCardsDeck() {
        return cardsDeck;
    }

    public void setCardsDeck(List<Card> cardsDeck) {
        this.cardsDeck = cardsDeck;
    }

}
