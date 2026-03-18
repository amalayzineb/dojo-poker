package game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CardTest {

    Card tr1;
    Card tr2;
    Card ca1;

    @BeforeEach
    void setUp() {
        tr1 = new Card(3,"Tr");
        tr2 = new Card(2,"Tr");
        ca1 = new Card(3,"Ca");
    }

    @Test
    void getColor() {
        setUp();
        assertEquals("Tr",tr1.getColor());
    }

    @Test
    void getValue() {
        setUp();
        assertEquals(3,tr1.getValue());
    }

    @Test
    void toStringTest() {
        setUp();
        assertEquals("3Tr",tr1.toString());
        assertEquals("2Tr",tr2.toString());
    }

    @Test
    void equalsTest() {
        setUp();
        assertTrue(tr1.equals(tr1));
        assertFalse(tr1.equals(tr2));
        assertFalse(tr1.equals(ca1));
        Card ca1bis = new Card(3,"Ca");
        assertTrue(ca1bis.equals(ca1));
    }
}