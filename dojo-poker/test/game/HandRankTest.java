package game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HandRankTest {

    private HandRank highCard;
    private HandRank pair;
    private HandRank twoPair;
    private HandRank brelan;
    private HandRank straight;
    private HandRank flush;
    private HandRank full;
    private HandRank fourOfAKind;
    private HandRank straightFlush;

    @BeforeEach
    void setUp() {
        highCard = HandRank.HIGH_CARD;
        pair = HandRank.PAIR;
        twoPair = HandRank.TWO_PAIR;
        brelan = HandRank.BRELAN;
        straight = HandRank.STRAIGHT;
        flush = HandRank.FLUSH;
        full = HandRank.FULL;
        fourOfAKind = HandRank.FOUR_OF_A_KIND;
        straightFlush = HandRank.STRAIGHT_FLUSH;
    }

    @Test
    void getScore() {
        assertEquals(100, highCard.getScore());
        assertEquals(200, pair.getScore());
        assertEquals(300, twoPair.getScore());
        assertEquals(400, brelan.getScore());
        assertEquals(500, straight.getScore());
        assertEquals(600, flush.getScore());
        assertEquals(700, full.getScore());
        assertEquals(900, fourOfAKind.getScore());
        assertEquals(1000, straightFlush.getScore());
        assertEquals(1100, HandRank.ROYAL_FLUSH.getScore());
    }

    @Test
    void rankFromScore() {
        assertEquals(HandRank.HIGH_CARD, HandRank.rankFromScore(150));
        assertEquals(HandRank.PAIR, HandRank.rankFromScore(250));
        assertEquals(HandRank.TWO_PAIR, HandRank.rankFromScore(350));
        assertEquals(HandRank.BRELAN, HandRank.rankFromScore(450));
        assertEquals(HandRank.STRAIGHT, HandRank.rankFromScore(550));
        assertEquals(HandRank.FLUSH, HandRank.rankFromScore(650));
        assertEquals(HandRank.FULL, HandRank.rankFromScore(750));
        assertEquals(HandRank.FULL, HandRank.rankFromScore(850));
        assertEquals(HandRank.FOUR_OF_A_KIND, HandRank.rankFromScore(950));
        assertEquals(HandRank.STRAIGHT_FLUSH, HandRank.rankFromScore(1050));
        assertEquals(HandRank.ROYAL_FLUSH, HandRank.rankFromScore(1150));
    }


    @Test
    void values() {
        HandRank[] ranks = HandRank.values();
        assertEquals(10, ranks.length);
        assertEquals(HandRank.HIGH_CARD, ranks[0]);
        assertEquals(HandRank.PAIR, ranks[1]);
        assertEquals(HandRank.TWO_PAIR, ranks[2]);
        assertEquals(HandRank.BRELAN, ranks[3]);
        assertEquals(HandRank.STRAIGHT, ranks[4]);
        assertEquals(HandRank.FLUSH, ranks[5]);
        assertEquals(HandRank.FULL, ranks[6]);
        assertEquals(HandRank.FOUR_OF_A_KIND, ranks[7]);
        assertEquals(HandRank.STRAIGHT_FLUSH, ranks[8]);
        assertEquals(HandRank.ROYAL_FLUSH, ranks[9]);


    }

    @Test
    void valueOf() {
        assertEquals(HandRank.HIGH_CARD, HandRank.valueOf("HIGH_CARD"));
        assertEquals(HandRank.PAIR, HandRank.valueOf("PAIR"));
        assertEquals(HandRank.TWO_PAIR, HandRank.valueOf("TWO_PAIR"));
        assertEquals(HandRank.BRELAN, HandRank.valueOf("BRELAN"));
        assertEquals(HandRank.STRAIGHT, HandRank.valueOf("STRAIGHT"));
        assertEquals(HandRank.FLUSH, HandRank.valueOf("FLUSH"));
        assertEquals(HandRank.FULL, HandRank.valueOf("FULL"));
        assertEquals(HandRank.FOUR_OF_A_KIND, HandRank.valueOf("FOUR_OF_A_KIND"));
        assertEquals(HandRank.STRAIGHT_FLUSH, HandRank.valueOf("STRAIGHT_FLUSH"));

        // Vérifie qu'une valeur incorrecte lance une exception
        assertThrows(IllegalArgumentException.class, () -> HandRank.valueOf("TEST"));
    }

}
