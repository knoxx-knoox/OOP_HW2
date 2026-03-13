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
import java.awt.*;

public final class TestFrame extends JFrame {

    public TestFrame(GameController controller) {
        this(controller, true);
    }

    TestFrame(GameController controller, boolean makeVisible) {
        super("Test grid");
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setLayout(new GridLayout(3, 3, 5, 5));

        Dimension cellSize = new Dimension(60, 60);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                final int row = r;
                final int col = c;
                JButton btn = new JButton("+");
                btn.setPreferredSize(cellSize);
                btn.addActionListener(e -> controller.onTestIncrement(row, col));
                add(btn);
            }
        }

        pack();
        setLocationRelativeTo(null);
        if (makeVisible) {
            setVisible(true);
        }
    }
}
