package game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DeckTest {

    private Deck deck;

    @BeforeEach
    void setUp() {
        deck = new Deck();
    }

    @Test
    void testInitialDeckHas52UniqueCards() {
        List<Card> cards = deck.getCardsDeck();
        // Vérifie qu'il y a bien 52 cartes
        assertEquals(52, cards.size(), "Le deck doit contenir 52 cartes au départ.");
        // Vérifie qu'il n'y a pas de doublons
        HashSet<Card> uniqueCards = new HashSet<>(cards);
        assertEquals(52, uniqueCards.size(), "Le deck ne doit contenir aucune carte en double.");
    }

    @Test
    void testGetCardsDeck() {
        List<Card> cards = deck.getCardsDeck();

        // Vérifie que la liste n'est pas nulle
        assertNotNull(cards, "getCardsDeck() ne doit pas retourner null.");

        // Vérifie que les cartes sont cohérentes (valeurs et couleurs valides)
        for (Card card : cards) {
            assertTrue(
                    card.getValue() >= 2 && card.getValue() <= 14,
                    "La valeur d'une carte doit être comprise entre 2 et 14."
            );
            assertTrue(
                    List.of("Tr", "Co", "Ca", "Pi").contains(card.getColor()),
                    "La couleur de la carte doit être l'une de : Tr, Co, Ca, Pi."
            );
        }
    }


    @Test
    void testDrawExistingCardRemovesIt() {
        Card card = new Card(2, "Tr");

        assertTrue(deck.drawCard(card), "Le retrait d'une carte existante doit réussir.");
        assertFalse(deck.getCardsDeck().contains(card), "La carte retirée ne doit plus être dans le deck.");
    }

    @Test
    void testDrawNonExistingCardFails() {
        Card fakeCard = new Card(20, "Tr"); // carte invalide
        assertFalse(deck.drawCard(fakeCard), "Le retrait d'une carte inexistante doit échouer.");
    }

    @Test
    void testDrawSameCardTwiceFailsSecondTime() {
        Card card = new Card(10, "Ca");

        assertTrue(deck.drawCard(card), "Le premier retrait doit réussir.");
        assertFalse(deck.drawCard(card), "Le deuxième retrait de la même carte doit échouer.");
    }

    @Test
    void testDrawCardFromEmptyDeckFails() {
        // Vide manuellement le deck
        deck.getCardsDeck().clear();

        Card card = new Card(5, "Tr");
        assertFalse(deck.drawCard(card), "Tirer une carte d'un deck vide doit échouer.");
    }

}
