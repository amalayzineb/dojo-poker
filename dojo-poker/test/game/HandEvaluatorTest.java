package game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;



import static org.junit.jupiter.api.Assertions.*;

class HandEvaluatorTest {

    private HandEvaluator evaluator;
    private Hand highCard, pair, brelan, twoPairs, fourOfAKind,
            straight, flush, straightFlush, full, royalFlush;


    @BeforeEach
    void setUp() {
        evaluator = new HandEvaluator();
        // Plus haute carte
        highCard = new Hand();
        highCard.addCard(new Card(2, "Tr"));
        highCard.addCard(new Card(5, "Co"));
        highCard.addCard(new Card(9, "Pi"));
        highCard.addCard(new Card(3, "Pi"));
        highCard.addCard(new Card(6, "Ca"));

        // Paire
        pair = new Hand();
        pair.addCard(new Card(3, "Tr"));
        pair.addCard(new Card(3, "Co"));
        pair.addCard(new Card(7, "Pi"));
        pair.addCard(new Card(8, "Pi"));
        pair.addCard(new Card(6, "Ca"));

        // Brelan
        brelan = new Hand();
        brelan.addCard(new Card(4, "Tr"));
        brelan.addCard(new Card(4, "Co"));
        brelan.addCard(new Card(4, "Pi"));
        brelan.addCard(new Card(8, "Ca"));
        brelan.addCard(new Card(6,"Pi"));

        // Deux paires
        twoPairs = new Hand();
        twoPairs.addCard(new Card(4, "Tr"));
        twoPairs.addCard(new Card(4, "Co"));
        twoPairs.addCard(new Card(6, "Pi"));
        twoPairs.addCard(new Card(6, "Ca"));
        twoPairs.addCard(new Card(9, "Tr"));

        // Carré
        fourOfAKind = new Hand();
        fourOfAKind.addCard(new Card(8, "Tr"));
        fourOfAKind.addCard(new Card(8, "Co"));
        fourOfAKind.addCard(new Card(8, "Pi"));
        fourOfAKind.addCard(new Card(8, "Ca"));
        fourOfAKind.addCard(new Card(5, "Tr"));

        // Suite
        straight = new Hand();
        straight.addCard(new Card(5, "Tr"));
        straight.addCard(new Card(6, "Co"));
        straight.addCard(new Card(7, "Pi"));
        straight.addCard(new Card(8, "Ca"));
        straight.addCard(new Card(9, "Tr"));


        // Couleur
        flush = new Hand();
        flush.addCard(new Card(2, "Pi"));
        flush.addCard(new Card(5, "Pi"));
        flush.addCard(new Card(8, "Pi"));
        flush.addCard(new Card(10, "Pi"));
        flush.addCard(new Card(13, "Pi"));

        // Quinte flush
        straightFlush = new Hand();
        straightFlush.addCard(new Card(5, "Co"));
        straightFlush.addCard(new Card(6, "Co"));
        straightFlush.addCard(new Card(7, "Co"));
        straightFlush.addCard(new Card(8, "Co"));
        straightFlush.addCard(new Card(9, "Co"));

        // Full
        full = new Hand();
        full.addCard(new Card(5,"Co"));
        full.addCard(new Card(5, "Pi"));
        full.addCard(new Card(5, "Ca"));
        full.addCard(new Card(2, "Pi"));
        full.addCard(new Card(2, "Ca"));

        // Quinte flush royale
        royalFlush = new Hand();
        royalFlush.addCard(new Card(10, "Co"));
        royalFlush.addCard(new Card(11, "Co"));
        royalFlush.addCard(new Card(12, "Co"));
        royalFlush.addCard(new Card(13, "Co"));
        royalFlush.addCard(new Card(14, "Co"));

    }



    @Test
    void testHighCard() {
        evaluator.evaluate(highCard);
        assertEquals(HandRank.HIGH_CARD.getScore() + highCard.getMax(), highCard.getRank());
    }

    @Test
    void testPair() {
        evaluator.evaluate(pair);
        assertEquals(HandRank.PAIR.getScore() + 3, pair.getRank());
    }


    @Test
    void testBrelan() {
        evaluator.evaluate(brelan);
        assertEquals(HandRank.BRELAN.getScore() + 4, brelan.getRank());
    }


    @Test
    void testTwoPairs() {
        evaluator.evaluate(twoPairs);
        assertEquals(HandRank.TWO_PAIR.getScore() + 4 + 6, twoPairs.getRank());
    }


    @Test
    void testFourOfAKind() {
        evaluator.evaluate(fourOfAKind);
        assertEquals(HandRank.FOUR_OF_A_KIND.getScore() + 8, fourOfAKind.getRank());
    }


    @Test
    void testStraight() {
        evaluator.evaluate(straight);
        assertEquals(HandRank.STRAIGHT.getScore() + 9, straight.getRank());
    }


    @Test
    void testFlush() {
        evaluator.evaluate(flush);
        assertEquals(HandRank.FLUSH.getScore() + flush.getMax(), flush.getRank());
    }

    @Test
    void testStraightFlush() {
        evaluator.evaluate(straightFlush);
        assertEquals(HandRank.STRAIGHT_FLUSH.getScore() + 9, straightFlush.getRank());
    }


    @Test
    void testFull() {
        evaluator.evaluate(full);
        assertEquals(HandRank.FULL.getScore() + full.getBrelanValue() * 14 + 2, full.getRank());
    }


    @Test
    void testRoyalFlush() {
        evaluator.evaluate(royalFlush);
        assertEquals(HandRank.ROYAL_FLUSH.getScore(), royalFlush.getRank());
    }


    @Test
    void testStraightFlushButNotRoyal() {
        evaluator.evaluate(straightFlush);
        assertEquals(HandRank.STRAIGHT_FLUSH.getScore() + 9, straightFlush.getRank());
        assertFalse(evaluator.hasRoyalStraightFlush(straightFlush));

    }

    @Test
    void testInvalidCases() {
        // Aucune de ces mains ne doit être à la fois suite ET flush royale
        assertFalse(evaluator.hasRoyalStraightFlush(highCard));
        assertFalse(evaluator.hasRoyalStraightFlush(pair));
        assertFalse(evaluator.hasRoyalStraightFlush(brelan));
        assertFalse(evaluator.hasRoyalStraightFlush(twoPairs));
        assertFalse(evaluator.hasRoyalStraightFlush(full));

        // Une main de flush ne doit pas être une suite
        assertFalse(evaluator.hasStraight(flush));

        // Une main de suite ne doit pas être une flush (si pas même couleur)
        assertFalse(evaluator.hasFlush(straight));

        // Une quinte flush simple ne doit pas être royale
        assertFalse(evaluator.hasRoyalStraightFlush(straightFlush));
    }



}