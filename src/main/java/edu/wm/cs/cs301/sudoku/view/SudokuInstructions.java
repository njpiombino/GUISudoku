package edu.wm.cs.cs301.sudoku.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Creates the GUI for the instruction JDialog
 */
public class SudokuInstructions {

    public SudokuInstructions() {}

    /**
     * Creates and displays the instructions JDialog
     */
    public static void showInstructions() {
        JDialog dialog = new JDialog();

        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
        dialog.setTitle("Instructions");

        JPanel panel = new JPanel();
        dialog.getContentPane().add(panel);
        panel.setLayout(new BorderLayout());

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        panel.add(textPanel, BorderLayout.CENTER);

        JLabel label1 = new JLabel(" Sudoku is a one-player puzzle game played on a 9x9 board. The goal is simple: you need to fill");
        textPanel.add(label1);

        JLabel label2 = new JLabel(" the board with the digits 1 through 9 on each row, column, and 3x3 grid without repetition.  ");
        textPanel.add(label2);

        JLabel lineLabel = new JLabel("   --------------------------------------------------------------------------------------------------------------------------------");
        textPanel.add(lineLabel);

        JLabel label3 = new JLabel(" To play, use the arrow keys to move around the board to select a spot, and type a number 1-9 ");
        textPanel.add(label3);

        JLabel label4 = new JLabel(" In order to delete one of your moves, type 0 on that spot. Starting values cannot be deleted.");
        textPanel.add(label4);

        JPanel buttonPanel = new JPanel();
        panel.add(buttonPanel,BorderLayout.SOUTH);

        JButton button = new JButton("Close");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });
        buttonPanel.add(button);

        dialog.pack();
    }
}
