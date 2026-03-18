package game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HandComparatorTest {

    private HandComparator comparator;

    @BeforeEach
    void setUp() {
        comparator = new HandComparator();
    }

    @Test
    void testCompareHighCardVsPair() {
        Hand highCard = new Hand();
        highCard.addCard(new Card(2,"Tr"));
        highCard.addCard(new Card(5, "Co"));
        highCard.addCard(new Card(9, "Pi"));
        highCard.addCard(new Card(7, "Ca"));
        highCard.addCard(new Card(11, "Tr"));

        Hand pair = new Hand();
        pair.addCard(new Card(3, "Tr"));
        pair.addCard(new Card(3, "Co"));
        pair.addCard(new Card(7, "Pi"));
        pair.addCard(new Card(9, "Ca"));
        pair.addCard(new Card(12, "Tr"));

        assertEquals(-1, comparator.compare(highCard, pair));
        assertEquals(1, comparator.compare(pair, highCard));
    }

    @Test
    void testComparePairVsBrelan() {
        Hand pair = new Hand();
        pair.addCard(new Card(3, "Tr"));
        pair.addCard(new Card(3, "Co"));
        pair.addCard(new Card(7, "Pi"));
        pair.addCard(new Card(9, "Ca"));
        pair.addCard(new Card(12, "Tr"));

        Hand brelan = new Hand();
        brelan.addCard(new Card(4, "Tr"));
        brelan.addCard(new Card(4, "Co"));
        brelan.addCard(new Card(4, "Pi"));
        brelan.addCard(new Card(9, "Ca"));
        brelan.addCard(new Card(11, "Tr"));

        assertEquals(-1, comparator.compare(pair, brelan));
        assertEquals(1, comparator.compare(brelan, pair));
    }

    @Test
    void testCompareHighCardVsHighCard() {
        Hand hand1 = new Hand();
        hand1.addCard(new Card(2, "Tr"));
        hand1.addCard(new Card(5, "Co"));
        hand1.addCard(new Card(9, "Pi"));
        hand1.addCard(new Card(7, "Ca"));
        hand1.addCard(new Card(12, "Tr"));

        Hand hand2 = new Hand();
        hand2.addCard(new Card(3, "Tr"));
        hand2.addCard(new Card(6, "Co"));
        hand2.addCard(new Card(10, "Pi"));
        hand2.addCard(new Card(8, "Ca"));
        hand2.addCard(new Card(12, "Tr"));

        assertEquals(0, comparator.compare(hand1, hand2)); // même rang → égalité
    }

    @Test
    void testComparePairVsPair() {
        Hand hand1 = new Hand();
        hand1.addCard(new Card(3, "Tr"));
        hand1.addCard(new Card(3, "Co"));
        hand1.addCard(new Card(7, "Pi"));
        hand1.addCard(new Card(9, "Ca"));
        hand1.addCard(new Card(12, "Tr"));

        Hand hand2 = new Hand();
        hand2.addCard(new Card(5, "Tr"));
        hand2.addCard(new Card(5, "Co"));
        hand2.addCard(new Card(2, "Pi"));
        hand2.addCard(new Card(8, "Ca"));
        hand2.addCard(new Card(11, "Tr"));

        assertEquals(-1, comparator.compare(hand1, hand2)); // la paire de 5 est plus forte que la paire de 3
    }

    @Test
    void testCompareBrelanVsBrelan() {
        Hand hand1 = new Hand();
        hand1.addCard(new Card(4, "Tr"));
        hand1.addCard(new Card(4, "Co"));
        hand1.addCard(new Card(4, "Pi"));
        hand1.addCard(new Card(9, "Ca"));
        hand1.addCard(new Card(11, "Tr"));

        Hand hand2 = new Hand();
        hand2.addCard(new Card(7, "Tr"));
        hand2.addCard(new Card(7, "Co"));
        hand2.addCard(new Card(7, "Pi"));
        hand2.addCard(new Card(10, "Ca"));
        hand2.addCard(new Card(12, "Tr"));

        assertEquals(-1, comparator.compare(hand1, hand2)); // le brelan de 7 est plus fort que le brelan de 4
    }

    @Test
    void testCompareTwoPairsVsPair() {
        Hand twoPairs = new Hand();
        twoPairs.addCard(new Card(4, "Tr"));
        twoPairs.addCard(new Card(4, "Co"));
        twoPairs.addCard(new Card(6, "Pi"));
        twoPairs.addCard(new Card(6, "Ca"));
        twoPairs.addCard(new Card(9, "Tr"));

        Hand pair = new Hand();
        pair.addCard(new Card(3, "Tr"));
        pair.addCard(new Card(3, "Co"));
        pair.addCard(new Card(8, "Pi"));
        pair.addCard(new Card(9, "Ca"));
        pair.addCard(new Card(11, "Tr"));

        assertEquals(1, comparator.compare(twoPairs, pair)); // deux paires gagnent
        assertEquals(-1, comparator.compare(pair, twoPairs));
    }


    @Test
    void testCompareTwoPairsVsBrelan() {
        Hand twoPairs = new Hand();
        twoPairs.addCard(new Card(4, "Tr"));
        twoPairs.addCard(new Card(4, "Co"));
        twoPairs.addCard(new Card(6, "Pi"));
        twoPairs.addCard(new Card(6, "Ca"));
        twoPairs.addCard(new Card(9, "Tr"));

        Hand brelan = new Hand();
        brelan.addCard(new Card(8, "Tr"));
        brelan.addCard(new Card(8, "Co"));
        brelan.addCard(new Card(8, "Pi"));
        brelan.addCard(new Card(2, "Ca"));
        brelan.addCard(new Card(11, "Tr"));

        assertEquals(-1, comparator.compare(twoPairs, brelan)); // brelan gagne
        assertEquals(1, comparator.compare(brelan, twoPairs));
    }

    @Test
    void testCompareSameHand() {
        Hand hand1 = new Hand(
                new Card(5, "Tr"),
                new Card(5, "Co"),
                new Card(9, "Pi"),
                new Card(7, "Ca"),
                new Card(11, "Tr")
        );
        Hand hand2 = new Hand(
                new Card(5, "Pi"),
                new Card(5, "Ca"),
                new Card(9, "Tr"),
                new Card(7, "Co"),
                new Card(11, "Pi")
        );

        assertEquals(0, comparator.compare(hand1, hand2)); // même combinaison, même valeur
    }

    @Test
    void testCompareFlushVsHighCard() {
        Hand flush = new Hand(
                new Card(2, "Tr"),
                new Card(5, "Tr"),
                new Card(9, "Tr"),
                new Card(7, "Tr"),
                new Card(11, "Tr")
        );
        Hand highCard = new Hand(
                new Card(3, "Co"),
                new Card(6, "Pi"),
                new Card(8, "Ca"),
                new Card(10, "Tr"),
                new Card(12, "Co")
        );

        assertEquals(1, comparator.compare(flush, highCard)); // flush gagne
        assertEquals(-1, comparator.compare(highCard, flush));
    }

    @Test
    void testCompareStraightVsPair() {
        Hand straight = new Hand(
                new Card(5, "Tr"),
                new Card(6, "Co"),
                new Card(7, "Pi"),
                new Card(8, "Ca"),
                new Card(9, "Tr")
        );
        Hand pair = new Hand(
                new Card(3, "Tr"),
                new Card(3, "Co"),
                new Card(7, "Pi"),
                new Card(9, "Ca"),
                new Card(12, "Tr")
        );

        assertEquals(1, comparator.compare(straight, pair));
        assertEquals(-1, comparator.compare(pair, straight));
    }

    @Test
    void testCompareStraightFlushVsFlush() {
        Hand straightFlush = new Hand(
                new Card(5, "Tr"),
                new Card(6, "Tr"),
                new Card(7, "Tr"),
                new Card(8, "Tr"),
                new Card(9, "Tr")
        );
        Hand flush = new Hand(
                new Card(2, "Co"),
                new Card(5, "Co"),
                new Card(8, "Co"),
                new Card(10, "Co"),
                new Card(13, "Co")
        );

        assertEquals(1, comparator.compare(straightFlush, flush));
        assertEquals(-1, comparator.compare(flush, straightFlush));
    }

    @Test
    void testCompareFourOfAKindVsBrelan() {
        Hand four = new Hand(
                new Card(8, "Tr"),
                new Card(8, "Co"),
                new Card(8, "Pi"),
                new Card(8, "Ca"),
                new Card(2, "Tr")
        );
        Hand brelan = new Hand(
                new Card(4, "Tr"),
                new Card(4, "Co"),
                new Card(4, "Pi"),
                new Card(9, "Ca"),
                new Card(11, "Tr")
        );

        assertEquals(1, comparator.compare(four, brelan));
        assertEquals(-1, comparator.compare(brelan, four));
    }


    @Test
    void testCompareStraightFlushVsStraight() {
        Hand straightFlush = new Hand(
                new Card(9, "Tr"),
                new Card(10, "Tr"),
                new Card(11, "Tr"),
                new Card(12, "Tr"),
                new Card(13, "Tr")
        );
        Hand straight = new Hand(
                new Card(9, "Co"),
                new Card(10, "Pi"),
                new Card(11, "Ca"),
                new Card(12, "Tr"),
                new Card(13, "Co")
        );

        assertEquals(1, comparator.compare(straightFlush, straight));
        assertEquals(-1, comparator.compare(straight, straightFlush));
    }

    @Test
    void testCompareFullVsBrelan() {
        Hand full = new Hand(
                new Card(3, "Tr"),
                new Card(3, "Co"),
                new Card(3, "Pi"),
                new Card(9, "Ca"),
                new Card(9, "Tr")
        );
        Hand brelan = new Hand(
                new Card(5, "Tr"),
                new Card(5, "Co"),
                new Card(5, "Pi"),
                new Card(11, "Ca"),
                new Card(7, "Tr")
        );

        assertEquals(1, comparator.compare(full, brelan));
        assertEquals(-1, comparator.compare(brelan, full));
    }

    @Test
    void testCompareFullVsDoublePair() {
        Hand full = new Hand(
                new Card(8, "Tr"),
                new Card(8, "Co"),
                new Card(8, "Pi"),
                new Card(12, "Ca"),
                new Card(12, "Tr")
        );
        Hand doublePair = new Hand(
                new Card(4, "Tr"),
                new Card(4, "Co"),
                new Card(9, "Pi"),
                new Card(9, "Ca"),
                new Card(11, "Tr")
        );

        assertEquals(1, comparator.compare(full, doublePair));
        assertEquals(-1, comparator.compare(doublePair, full));
    }

    @Test
    void testCompareFullVsFullHigherBrelan() {
        Hand fullLow = new Hand(
                new Card(7, "Tr"),
                new Card(7, "Co"),
                new Card(7, "Pi"),
                new Card(14, "Ca"),
                new Card(14, "Tr")
        );
        Hand fullHigh = new Hand(
                new Card(8, "Tr"),
                new Card(8, "Co"),
                new Card(8, "Pi"),
                new Card(2, "Ca"),
                new Card(2, "Tr")
        );

        assertEquals(-1, comparator.compare(fullLow, fullHigh));
        assertEquals(1, comparator.compare(fullHigh, fullLow));
    }

    @Test
    void testCompareFullSameBrelanDifferentPair() {
        Hand fullSmallPair = new Hand(
                new Card(10, "Tr"),
                new Card(10, "Co"),
                new Card(10, "Pi"),
                new Card(4, "Ca"),
                new Card(4, "Tr")
        );
        Hand fullBigPair = new Hand(
                new Card(10, "Tr"),
                new Card(10, "Co"),
                new Card(10, "Pi"),
                new Card(7, "Ca"),
                new Card(7, "Tr")
        );

        assertEquals(-1, comparator.compare(fullSmallPair, fullBigPair));
        assertEquals(1, comparator.compare(fullBigPair, fullSmallPair));
    }

    @Test
    void testCompareFullVsFourOfAKind() {
        Hand full = new Hand(
                new Card(9, "Tr"),
                new Card(9, "Co"),
                new Card(9, "Pi"),
                new Card(13, "Ca"),
                new Card(13, "Tr")
        );
        Hand four = new Hand(
                new Card(11, "Tr"),
                new Card(11, "Co"),
                new Card(11, "Pi"),
                new Card(11, "Ca"),
                new Card(2, "Tr")
        );

        assertEquals(-1, comparator.compare(full, four));
        assertEquals(1, comparator.compare(four, full));
    }




}
