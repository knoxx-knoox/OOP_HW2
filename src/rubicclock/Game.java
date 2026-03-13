/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rubicclock;
/**
 *
 * @author knoxy
 */
public final class Game {
    private final Board board = new Board();
    private int steps;

    public Game() {
        restart();
    }

    /**
     * restarts the game by resetting the step counter and randomizing the board.
     */
    public void restart() {
        steps = 0;
        board.randomize();
    }

    /**
     * applies the effect of pressing a corner button and increments the step
     *
     * @param corner the pressed corner button
     */
    public void press(Corner corner) {
        board.apply(corner);
        steps++;
    }

    /**
     * to check if the game is solved
     */
    public boolean isSolved() {
        return board.isSolved();
    }

    public int getSteps() {
        return steps;
    }

    public int getHour(int r, int c) {
        return board.getHour(r, c);
    }
    /**
     * used for testing to make sure game can end, increments clock at given parameters
     *
     * @param r logical row (0-2)
     * @param c logical column (0-2)
     */
    public void incrementClockAt(int r, int c) {
        board.incrementAt(r, c);
    }
}


