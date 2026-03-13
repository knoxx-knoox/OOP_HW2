/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rubicclock;
/**
 *
 * @author knoxy
 */
import javax.swing.SwingUtilities;

public final class Main {
    /**
     * launches the game
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Game model = new Game();
            GameFrame view = new GameFrame();
            new GameController(model, view);
        });
    }
}

