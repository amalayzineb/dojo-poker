package game;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SpecialCardValuesTest {

    @Test
    void testGetValue() {
        assertEquals(11, SpecialCardValues.V.getValue());
        assertEquals(12, SpecialCardValues.D.getValue());
        assertEquals(13, SpecialCardValues.R.getValue());
        assertEquals(14, SpecialCardValues.A.getValue());
    }

    @Test
    void testCharToInt() {
        assertEquals(11, SpecialCardValues.charToInt('V'));
        assertEquals(12, SpecialCardValues.charToInt('D'));
        assertEquals(13, SpecialCardValues.charToInt('R'));
        assertEquals(14, SpecialCardValues.charToInt('A'));

        // Tester la casse minuscule
        assertEquals(11, SpecialCardValues.charToInt('v'));
        assertEquals(12, SpecialCardValues.charToInt('d'));

        // Tester un symbole invalide
        assertEquals(-1, SpecialCardValues.charToInt('X'));
    }

    @Test
    void testToString() {
        assertEquals("V", SpecialCardValues.V.toString());
        assertEquals("D", SpecialCardValues.D.toString());
        assertEquals("R", SpecialCardValues.R.toString());
        assertEquals("A", SpecialCardValues.A.toString());
    }
}
