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

public final class GameFrame extends JFrame {
    private final JLabel[][] cells = new JLabel[3][3];
    private GameController controller;
    private final JLabel stepsLabel = new JLabel("Steps: 0");

    public GameFrame() {
        this(true);
    }

    GameFrame(boolean makeVisible) {
        super("Rubic Clock");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container cp = getContentPane();
        cp.setLayout(new BorderLayout(5, 5));

        JPanel boardPanel = new JPanel(new GridLayout(5, 5, 5, 5));
        Dimension cellSize = new Dimension(60, 60);

        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                if (r % 2 == 0 && c % 2 == 0) {
                    int lr = r / 2;
                    int lc = c / 2;
                    JLabel lbl = new JLabel("12", SwingConstants.CENTER);
                    lbl.setPreferredSize(cellSize);
                    lbl.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                    cells[lr][lc] = lbl;
                    boardPanel.add(lbl);
                }
                else if (r % 2 == 1 && c % 2 == 1) {
                    JButton btn = new JButton("+");
                    btn.setPreferredSize(cellSize);
                    final Corner corner;
                    if (r == 1 && c == 1) {
                        corner = Corner.TOP_LEFT;
                    }
                    else if (r == 1 && c == 3) {
                        corner = Corner.TOP_RIGHT;
                    }
                    else if (r == 3 && c == 1) {
                        corner = Corner.BOTTOM_LEFT;
                    }
                    else {
                        corner = Corner.BOTTOM_RIGHT;
                    }
                   btn.addActionListener(e -> {
                        if (controller != null) {
                            controller.onCorner(corner);
                        }
                    });

                    boardPanel.add(btn);

                }
                else {
                    JButton dummy = new JButton();
                    dummy.setPreferredSize(cellSize);
                    dummy.setEnabled(false);
                    boardPanel.add(dummy);
                }
            }
        }

        JButton restartButton = new JButton("Restart");
        restartButton.addActionListener(e -> {
            if (controller != null) {
                controller.onRestart();
            }
        });

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        bottomPanel.add(restartButton, BorderLayout.WEST);
        bottomPanel.add(stepsLabel, BorderLayout.CENTER);

        JMenuBar menuBar = new JMenuBar();
        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem openTestItem = new JMenuItem("Open test grid");
        openTestItem.addActionListener(e -> {
            if (controller != null) {
                controller.onOpenTestWindow();
            }
        });
        toolsMenu.add(openTestItem);
        menuBar.add(toolsMenu);
        setJMenuBar(menuBar);

        cp.add(boardPanel, BorderLayout.CENTER);
        cp.add(bottomPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        if (makeVisible) {
            setVisible(true);
        }
    }

    /**
     * binds the controller to this view.
     */ 
    public void bindController(GameController controller) {
        this.controller = controller;
    }
    /**
     * updates and shows the current board state and step count.
     */
    public void showBoard(int[][] hours, int steps) {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                cells[r][c].setText(String.valueOf(hours[r][c]));
            }
        }
        stepsLabel.setText("Steps: " + steps);
    }
}
