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
public class GameTest {
    public GameTest() {
    }

    @Test
    public void testPressUpdatesBoardAndStepCount() {
        Game game = new Game();
        int before = game.getHour(0, 0);

        game.press(Corner.TOP_LEFT);

        assertEquals(1, game.getSteps());
        assertEquals(before % 12 + 1, game.getHour(0, 0));
    }

    @Test
    public void testIncrementClockAtDoesNotChangeSteps() {
        Game game = new Game();
        int initialSteps = game.getSteps();
        int before = game.getHour(1, 1);

        game.incrementClockAt(1, 1);

        assertEquals(initialSteps, game.getSteps());
        assertEquals(before % 12 + 1, game.getHour(1, 1));
    }

    @Test
    public void testRestartClearsStepCounterAndReRandomizes() {
        Game game = new Game();
        game.press(Corner.TOP_LEFT);
        assertTrue(game.getSteps() > 0);

        game.restart();

        assertEquals(0, game.getSteps());
        assertFalse(game.isSolved());
    }

    @Test
    public void testIsSolvedBecomesTrueAfterAllClocksSetToTwelve() {
        Game game = new Game();
        forceSolved(game);

        assertTrue(game.isSolved());
        assertEquals(0, game.getSteps());
    }

    private static void forceSolved(Game game) {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                while (game.getHour(r, c) != 12) {
                    game.incrementClockAt(r, c);
                }
            }
        }
    }
    
}
