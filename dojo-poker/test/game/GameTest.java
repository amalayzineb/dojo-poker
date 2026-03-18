package game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    Game game;
    Hand handSimple;   // aucune combinaison
    Hand handPair;     // une paire
    Hand handBrelan;   // un brelan
    Hand handFour;     // un carré
    Hand handTwoPairs; // deux paires

    String goodStringHand;
    String badStringHand1;
    String badColorStringHand;
    String handSimpleString;
    String handPairString;
    String handBrelanString;

    @BeforeEach
    void setUp() {
        handSimple = new Hand(
                new Card(2, "Tr"),
                new Card(5, "Tr"),
                new Card(7, "Tr"),
                new Card(9, "Tr"),
                new Card(11, "Tr")
        );

        handPair = new Hand(
                new Card(4, "Tr"),
                new Card(4, "Tr"),
                new Card(6, "Tr"),
                new Card(9, "Tr"),
                new Card(13, "Tr")
        );

        handBrelan = new Hand(
                new Card(10, "Tr"),
                new Card(8, "Tr"),
                new Card(8, "Tr"),
                new Card(3, "Tr"),
                new Card(8, "Tr")
        );

        handFour = new Hand(
                new Card(5, "Tr"),
                new Card(5, "Co"),
                new Card(5, "Pi"),
                new Card(5, "Ca"),
                new Card(2, "Tr")
        );

        handTwoPairs = new Hand(
                new Card(6, "Tr"),
                new Card(6, "Co"),
                new Card(3, "Pi"),
                new Card(3, "Ca"),
                new Card(9, "Tr")
        );

        handSimpleString = "2Tr 5Tr 7Tr 9Tr VTr";
        handPairString = "4Tr 4Tr 6Tr 9Tr RTr";
        handBrelanString = "10Tr 8Tr 8Tr 3Tr 8Tr";
        goodStringHand = "2Tr 4Pi ACa 8Co 10Co";
        badStringHand1 = "1Tr 4Pi ACa 8Co 0Co";
        badColorStringHand = "10tr 10Pi 10Ca 10Co";

        game = new Game(handPair, handSimple);
    }

    // TESTS DE BASE
    @Test
    void testGetHands() {
        assertEquals(handPair, game.getHand1());
        assertEquals(handSimple, game.getHand2());
    }

    // TESTS DES MÉTHODES STATIQUES DE MAIN
    @Test
    void testVerifyStringHand() {
        assertTrue(Main.verifyStringHand(goodStringHand));
        assertFalse(Main.verifyStringHand(badStringHand1));
        assertFalse(Main.verifyStringHand(badColorStringHand));
    }

    @Test
    void testReadValidHandSimple() {
        Deck deck = new Deck();
        Scanner sc = new Scanner("2Tr 4Pi ACa 8Co 10Co\n");
        String result = Main.readValidHand(sc, 1,deck);
        assertEquals("2Tr 4Pi ACa 8Co 10Co", result);
    }

    @Test
    void testVerifyNoDuplicates(){
        Deck deck = new Deck();
        assertTrue(Main.verifyNoDuplicates(goodStringHand,deck));
        assertFalse(deck.getCardsDeck().contains(new Card(2,"Tr")));
        assertFalse(Main.verifyNoDuplicates(goodStringHand,deck));

        String duplicateString = "3Tr 5Pi ACa 8Co 10Ca";
        String uniqueString = "9Tr 9Pi 9Ca 9Co ACo";

        assertFalse(Main.verifyNoDuplicates(duplicateString,deck));
        assertTrue(deck.getCardsDeck().contains(new Card(10,"Ca")));
        assertTrue(Main.verifyNoDuplicates(uniqueString,deck));
        assertFalse(deck.getCardsDeck().contains(new Card(9,"Tr")));
    }

    // TESTS DE LOGIQUE DU JEU
    @Test
    void testStringToHand() {
        assertEquals(handSimple, game.stringToHand(handSimpleString));
        assertEquals(handPair, game.stringToHand(handPairString));
        assertEquals(handBrelan, game.stringToHand(handBrelanString));
    }

    @Test
    void testGetWinningCombination_BrelanVsPair() {
        game = new Game(handBrelan, handPair);
        String result = game.getWinningCombination();
        assertTrue(result.contains("La main 1") || result.contains("La main 2"));
    }

    @Test
    void testGetWinningCombination_FourVsBrelan() {
        game = new Game(handFour, handBrelan);
        String result = game.getWinningCombination();
        assertTrue(result.contains("La main 1") || result.contains("La main 2"));
    }

    @Test
    void testGetWinningCombination_TwoPairsVsPair() {
        game = new Game(handTwoPairs, handPair);
        String result = game.getWinningCombination();
        assertTrue(result.contains("La main 1") || result.contains("La main 2"));
    }

    @Test
    void testGetWinningCombination_EqualHands() {
        game = new Game(handSimple, handSimple);
        String result = game.getWinningCombination();
        assertTrue(result.contains("Égalité") || result.contains("Egalité"));
    }

    @Test
    void testGetWinningCombination_HighCard() {
        game = new Game(handSimple, handPair);
        String result = game.getWinningCombination();
        assertTrue(result.contains("carte haute") || result.contains("gagne"));
    }

    // TESTS D'ÉGALITÉ
    @Test
    void testEqualsTrueAndFalse() {
        Game g1 = new Game(handPair, handSimple);
        Game g2 = new Game(handPair, handSimple);
        Game g3 = new Game(handBrelan, handSimple);

        assertEquals(g1, g2, "Deux parties identiques devraient être égales");
        assertNotEquals(g1, g3, "Deux parties différentes ne doivent pas être égales");
    }

    @Test
    void testEqualsSameObject() {
        assertEquals(game, game); // même instance → égalité vraie
    }
}
