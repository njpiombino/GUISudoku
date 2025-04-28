package edu.wm.cs.cs301.sudoku.view;

import edu.wm.cs.cs301.sudoku.controller.SudokuController;
import edu.wm.cs.cs301.sudoku.model.SudokuPuzzle;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Creates and manages the GUI for the main sudoku board frame
 */
public class SudokuGUI {

    private SudokuPuzzle puzzle;
    private int[][] currentBoard;
    private static JLabel[][] labelBoard;
    private static JFrame frame;
    private JPanel panel;

    public SudokuGUI(SudokuPuzzle p) {
        puzzle = p;
        currentBoard = puzzle.getCurrent();
        labelBoard = new JLabel[9][9];

        frame = new JFrame("SudokuGUI");
        frame.setVisible(true);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setSize(400,500);
        frame.setResizable(false);

        createMenuBar();

        panel = new JPanel();
        panel.setLayout(new GridLayout(3,3));
        frame.getContentPane().add(panel);

        for (int i = 0; i<3; i++) {
            for (int j = 0; j<3; j++) {
                JPanel currentPanel = new JPanel();
                currentPanel.setLayout(new GridLayout(3, 3, 5, 5));
                panel.add(currentPanel);
                Border lineBorder = BorderFactory.createLineBorder(Color.BLACK, 2); // Black line, 2 pixels thick
                currentPanel.setBorder(lineBorder);

                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        JLabel currentLabel = new JLabel("",JLabel.CENTER);
                        currentLabel.setOpaque(true);
                        currentLabel.setFont(new Font("Arial", Font.BOLD, 20));
                        currentLabel.setBackground(Color.white);
                        currentPanel.add(currentLabel);
                        labelBoard[r+i*3][c+j*3] = currentLabel;
                        if (currentBoard[r+i*3][c+j*3]==0) {
                            currentLabel.setText("  -  ");
                        }
                        else {
                            currentLabel.setText("  " + currentBoard[r + i * 3][c + j * 3] + "  ");
                        }
                    }
                }
            }
        }

        labelBoard[4][4].setBackground(Color.lightGray); //initial starting spot, middle of screen

        frame.pack();

        frame.addKeyListener(new SudokuController(puzzle));
    }

    /**
     * Creates the menu bar
     */
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu file = new JMenu("Menu");

        JMenuItem restart = new JMenuItem("Start Over");
        restart.setToolTipText("New game");
        restart.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                //new game
                newGame();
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
                endGame();
            }
        });
        file.add(fileClose);

        menuBar.add(file);

        frame.setJMenuBar(menuBar);
    }

    /**
     * Inserts a number onto the GUI sudoku board to be displayed
     * @param r row position of insertion
     * @param c column position of insertion
     * @param n number to be inserted
     */
    public static void insertNumber(int r, int c, int n) {
        if (n==0) {
            labelBoard[r][c].setText("  -  ");
        }
        else {
            labelBoard[r][c].setText("  " + n + "  ");
        }
        frame.repaint();
    }

    /**
     * Creates a JDialog that displays text informing the user that their move is invalid
     */
    public static void invalidMove() {
        JDialog invalid = new JDialog();
        JLabel label = new JLabel("Move is invalid, please try again");
        label.setFont(new Font("Arial", Font.ITALIC, 20));
        invalid.getContentPane().add(label);
        invalid.setLocationRelativeTo(null);
        invalid.setVisible(true);
        invalid.pack();
    }

    /**
     * Colors the current selected spot light gray, and the previous spot white
     * @param r row position of current spot
     * @param c column position of current spot
     * @param d direction of new spot from previous spot
     */
    public static void colorLabels(int r, int c, String d) {
        switch (d) {
            case "right":
                labelBoard[r][(c+8)%9].setBackground(Color.white);
                break;
            case "left":
                labelBoard[r][(c+1)%9].setBackground(Color.white);
                break;
            case "up":
                labelBoard[(r+1)%9][c].setBackground(Color.white);
                break;
            case "down":
                labelBoard[(r+8)%9][c].setBackground(Color.white);
                break;
        }
        labelBoard[r][c].setBackground(Color.lightGray);
        frame.repaint();
    }

    /**
     * Creates a JDialog that displays text informing the user that they won and prompts the user
     * with two choices: to play again or to quit
     */
    public static void gameEndDialog() {
        JDialog gameEnd = new JDialog();
        gameEnd.setLocationRelativeTo(null);
        gameEnd.setVisible(true);

        JPanel panel = new JPanel();
        gameEnd.getContentPane().add(panel);
        panel.setLayout(new BorderLayout());

        JLabel label = new JLabel("Congratulations, you won!!!");
        label.setFont(new Font("Arial", Font.ITALIC, 20));
        panel.add(label,BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        JButton button = new JButton("Play Again");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                newGame();
            }
        });
        buttonPanel.add(button);

        JButton button2 = new JButton("Quit");
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                endGame();
            }
        });
        buttonPanel.add(button2);

        panel.add(buttonPanel,BorderLayout.SOUTH);

        gameEnd.pack();
    }

    /**
     * Ends the game
     */
    private static void endGame() {
        frame.dispose();
        System.exit(0);
    }

    /**
     * Starts a new game
     */
    private static void newGame() {
        frame.dispose();
        new SudokuGUI(new SudokuPuzzle());
    }

}
