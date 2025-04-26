package edu.wm.cs.cs301.sudoku.view;

import edu.wm.cs.cs301.sudoku.model.SudokuPuzzle;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SudokuGUI {

    private SudokuPuzzle puzzle;
    private int[][] currentBoard;
    private JLabel[][] labelBoard;
    private JFrame frame;
    private JPanel panel;

    public SudokuGUI() {
        puzzle = new SudokuPuzzle();
        currentBoard = puzzle.getCurrent();
        labelBoard = new JLabel[9][9];

        frame = new JFrame("SudokuGUI");
        frame.setVisible(true);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setSize(400,500);
        frame.setResizable(false);

        JMenuBar menuBar = new JMenuBar();
        JMenu file = new JMenu("File");

        JMenuItem restart = new JMenuItem("Start Over");
        restart.setToolTipText("Restart game");
        restart.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                //restart game
                frame.dispose();
                new SudokuGUI();
            }
        });
        file.add(restart);

        JMenuItem instructions = new JMenuItem("Instructions");
        instructions.setToolTipText("Show instructions");
        instructions.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                //show instructions
                SudokuInstructions.showInstructions();
            }
        });
        file.add(instructions);

        JMenuItem fileClose = new JMenuItem("Close");
        fileClose.setToolTipText("Exit application");
        fileClose.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                //close game
                frame.dispose();
            }
        });
        file.add(fileClose);

        menuBar.add(file);

        frame.setJMenuBar(menuBar);
    }

}
