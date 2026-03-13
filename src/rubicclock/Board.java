/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rubicclock;
/**
 *
 * @author knoxy
 */
import java.util.Random;

public final class Board {
    private final Clock[][] grid = new Clock[3][3];
    private final Random rnd = new Random();

    public Board() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                grid[r][c] = new Clock(12);
            }
        }
    }

    public int getHour(int r, int c) {
        checkIndex(r, c);
        return grid[r][c].getHour();
    }

    /**
     * fills the board with random hours, never gives a solved one, always givers a solvable one
     */
    public void randomize() {
        do {
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    grid[r][c].setHour(12);
                }
            }
            for (Corner corner : Corner.values()) {
                int mix= rnd.nextInt(100);
                for (int i = 0; i < mix; i++) {
                    apply(corner);
                }
            }
        } while (isSolved());
    }

    /**
     * applies the mutation associated with a corner button press
     *
     * @param corner the corner button that is being pressed
     */
    public void apply(Corner corner) {
        switch (corner) {
            case TOP_LEFT:
                tick(0,0); tick(0,1); tick(1,0); tick(1,1);
                break;
            case TOP_RIGHT:
                tick(0,1); tick(0,2); tick(1,1); tick(1,2);
                break;
            case BOTTOM_LEFT:
                tick(1,0); tick(1,1); tick(2,0); tick(2,1);
                break;
            case BOTTOM_RIGHT:
                tick(1,1); tick(1,2); tick(2,1); tick(2,2);
                break;
        }
    }
    /**
     * increases the hour of a specific clock by one (used by test window)
     *
     * @param r row (0-2)
     * @param c column (0-2)
     */
    public void incrementAt(int r, int c) {
        checkIndex(r, c);
        tick(r, c);
    }

    /**
     * checks whether all clocks show 12
     */
    public boolean isSolved() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (grid[r][c].getHour() != 12) return false;
            }
        }
        return true;
    }

    /**
     * increases the hour of a specific clock by one
     */
    private void tick(int r, int c) {
        grid[r][c].tick();
    }

    /**
     * ensures that the given coordinates are valid
     *
     * @throws IndexOutOfBoundsException when the coordinates are invalid
     */
    private static void checkIndex(int r, int c) {
        if (r < 0 || r >= 3 || c < 0 || c >= 3) throw new IndexOutOfBoundsException();
    }
}
