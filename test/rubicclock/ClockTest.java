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
public class ClockTest {
    
    public ClockTest() {
    }

    @Test
    public void testGetAndSetHour() {
        Clock clock = new Clock(3);
        assertEquals(3, clock.getHour());

        clock.setHour(7);
        assertEquals(7, clock.getHour());
    }

    @Test
    public void testSetHourRejectsOutOfRangeValues() {
        Clock clock = new Clock(12);

        try {
            clock.setHour(0);
            fail("Expected IllegalArgumentException for hour 0");
        } catch (IllegalArgumentException ex) {
            // expected
        }

        try {
            clock.setHour(13);
            fail("Expected IllegalArgumentException for hour 13");
        } catch (IllegalArgumentException ex) {
            // expected
        }
    }

    @Test
    public void testTickWrapsAfterTwelve() {
        Clock clock = new Clock(12);
        clock.tick();
        assertEquals(1, clock.getHour());

        clock = new Clock(5);
        clock.tick();
        assertEquals(6, clock.getHour());
    }
    
}
