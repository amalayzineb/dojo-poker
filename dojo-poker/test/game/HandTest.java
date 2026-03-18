package game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HandTest {

    private Hand simpleHand;
    private Hand pairHand;
    private Hand brelanHand;
    private Card card2, card3, card4, card6, card9, card10;

    @BeforeEach
    void setUp() {
        card2 = new Card(2, "Tr");
        card3 = new Card(3, "Tr");
        card4 = new Card(4, "Tr");
        card6 = new Card(6, "Tr");
        card9 = new Card(9, "Tr");
        card10 = new Card(10, "Tr");

        // main sans paire ni brelan
        simpleHand = new Hand(card2, card3, card6, card9, card10);

        // main avec une paire
        pairHand = new Hand(
                card4,
                card6,
                new Card(9, "Ca"),
                new Card(10, "Pi"),
                new Card(4, "Co")
        );

        // main avec un brelan
        brelanHand = new Hand(
                card2,
                card9,
                new Card(2, "Co"),
                new Card(2, "Ca"),
                new Card(5, "Pi")
        );
    }


    @Test
    void testGetCards() {
        assertEquals(5, simpleHand.getCards().size());
        assertEquals(2, simpleHand.getCards().get(0).getValue());
        assertEquals(10, simpleHand.getCards().get(4).getValue());
    }

    @Test
    void testAddCard() {
        Hand hand = new Hand();
        hand.addCard(card3);
        hand.addCard(card6);
        assertEquals(2, hand.getCards().size());
        assertTrue(hand.getCards().contains(card3));
        assertTrue(hand.getCards().contains(card6));
    }

    @Test
    void testRank() {
        simpleHand.setRank(600); //valeur au hasard ici
        assertEquals(600, simpleHand.getRank());
    }

    @Test
    void testGetMax() {
        assertEquals(10, simpleHand.getMax());
        assertEquals(10, pairHand.getMax());
        assertEquals(9, brelanHand.getMax());
    }

    @Test
    void testGetPairs() {
        ArrayList<Hand> pairs = pairHand.getPairs();
        assertEquals(1, pairs.size());
        assertEquals(4, pairs.get(0).getCards().get(0).getValue());
        assertEquals(2, pairs.get(0).getCards().size());
    }

    @Test
    void testGetPairValues() {
        ArrayList<Integer> values = pairHand.getPairValues();
        assertEquals(1, values.size());
        assertEquals(4, values.get(0));
    }


    @Test
    void testGetBrelanValue() {
        assertEquals(2, brelanHand.getBrelanValue());
        assertEquals(-1, simpleHand.getBrelanValue());
    }

    @Test
    void testToString() {
        String str = simpleHand.toString();
        assertTrue(str.contains("2"));
        assertTrue(str.contains("10"));
    }

    @Test
    void testEquals() {
        Hand pairCopy = new Hand();
        for (Card c : pairHand.getCards()) {
            pairCopy.addCard(new Card(c.getValue(), c.getColor()));
        }
        assertEquals(pairHand, pairCopy);
        assertNotEquals(simpleHand, pairHand);
    }
}