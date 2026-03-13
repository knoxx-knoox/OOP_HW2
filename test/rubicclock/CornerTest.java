/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package rubicclock;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author knoxy
 */
public class CornerTest {
    
    public CornerTest() {
    }

    @Test
    public void testValues() {
        Corner[] expected = {
            Corner.TOP_LEFT,
            Corner.TOP_RIGHT,
            Corner.BOTTOM_LEFT,
            Corner.BOTTOM_RIGHT
        };
        assertArrayEquals(expected, Corner.values());
    }

    @Test
    public void testValueOf() {
        assertEquals(Corner.TOP_LEFT, Corner.valueOf("TOP_LEFT"));
        assertEquals(Corner.BOTTOM_RIGHT, Corner.valueOf("BOTTOM_RIGHT"));

        try {
            Corner.valueOf("UNKNOWN");
            fail("Expected IllegalArgumentException for invalid corner");
        } catch (IllegalArgumentException ex) {
            // expected
        }
    }
    
}
