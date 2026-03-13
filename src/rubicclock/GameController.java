/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rubicclock;
/**
 *
 * @author knoxy
 */
import javax.swing.*;

public final class GameController {
    private final Game model;
    private final GameFrame view;
    private TestFrame testFrame;

    public GameController(Game model, GameFrame view) {
        this.model = model;
        this.view = view;
        this.view.bindController(this);
        refreshView();
    }

    /**
     * handles a corner button press from the view
     * @param corner the corner that was pressed
     */
    public void onCorner(Corner corner) {
        model.press(corner);
        refreshView();
        checkSolved();
    }

    /**
     * resets the game when the user selects "Restart" from the menu
     */
    public void onRestart() {
        model.restart();
        refreshView();
    }
    /**
     * opens the debug test window when the user selects it from the menu
     */
    public void onOpenTestWindow() {
        if (testFrame == null) {
            testFrame = new TestFrame(this);
        } else {
            testFrame.setVisible(true);
            testFrame.toFront();
        }
    }
    /**
     * responds to a request from the test window to increment a specific clock
     *
     * @param row logical row (0-2)
     * @param col logical column (0-2)
     */
    public void onTestIncrement(int row, int col) {
        model.incrementClockAt(row, col);
        refreshView();
        checkSolved();
    }

    /**
     * shows the current state of the model in the view
     */
    private void refreshView() {
        int[][] hours = new int[3][3];
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                hours[r][c] = model.getHour(r, c);
            }
        }
        view.showBoard(hours, model.getSteps());
    }

    /**
     * shows a dialog if the puzzle is solved
     */
    private void checkSolved() {
        if (model.isSolved()) {
            JOptionPane.showMessageDialog(view,
                    "Solved in " + model.getSteps() + " steps.",
                    "Finished",
                    JOptionPane.INFORMATION_MESSAGE);
            onRestart();
        }
    }
}

