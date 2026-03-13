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
public class BoardTest {
    
    public BoardTest() {
    }

    @Test
    public void testInitialBoardIsSolvedWithAllTwelve() {
        Board board = new Board();
        assertTrue(board.isSolved());

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                assertEquals(12, board.getHour(r, c));
            }
        }
    }

    @Test
    public void testApplyCornerAdjustsCorrectClocks() {
        Board board = new Board();
        board.apply(Corner.TOP_LEFT);

        assertEquals(1, board.getHour(0, 0));
        assertEquals(1, board.getHour(0, 1));
        assertEquals(1, board.getHour(1, 0));
        assertEquals(1, board.getHour(1, 1));

        assertEquals(12, board.getHour(0, 2));
        assertEquals(12, board.getHour(2, 2));
    }

    @Test
    public void testRandomizeProducesUnsolvedBoardWithValidHours() {
        Board board = new Board();
        board.randomize();

        assertFalse(board.isSolved());

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                int hour = board.getHour(r, c);
                assertTrue("hour should be between 1 and 12", hour >= 1 && hour <= 12);
            }
        }
    }

    @Test
    public void testIncrementAtCyclesThroughHours() {
        Board board = new Board();
        board.incrementAt(2, 2);
        assertEquals(1, board.getHour(2, 2));

        for (int i = 0; i < 11; i++) {
            board.incrementAt(2, 2);
        }
        assertEquals(12, board.getHour(2, 2));
    }

    @Test
    public void testGetHourRejectsInvalidCoordinates() {
        Board board = new Board();
        try {
            board.getHour(-1, 0);
            fail("Expected IndexOutOfBoundsException for negative row");
        } catch (IndexOutOfBoundsException ex) {
            // expected
        }

        try {
            board.getHour(0, 3);
            fail("Expected IndexOutOfBoundsException for column >= 3");
        } catch (IndexOutOfBoundsException ex) {
            // expected
        }
    }
}
