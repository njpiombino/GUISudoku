package edu.wm.cs.cs301.sudoku.model;

import edu.wm.cs.cs301.sudoku.view.SudokuGUI;

public class SudokuPuzzle {
    public static final int NUM_ROWS = 9;
    public static final int NUM_COLS = 9;

    public static final int EMPTY = 0;

    // the current version of the puzzle including valid player moves
    private final int[][] current = new int[NUM_ROWS][NUM_COLS];

    // the solution to the current puzzle
    private final int[][] solution = new int[NUM_ROWS][NUM_COLS];

    private int[][] start = new int[NUM_ROWS][NUM_COLS];
    private int counter;

    private int row = 4;
    private int col = 4;

    private SudokuGUI sudokuGUI;

    public SudokuPuzzle() {
        setUp();
        for (int r = 0; r<9; r++) {
            for (int c = 0; c<9; c++) {
                start[r][c] = current[r][c];
            }
        }
        sudokuGUI = new SudokuGUI(this);
    }

    public int[][] getCurrent() {
        return current;
    }

    public int[][] getSolution() {
        return solution;
    }

    public int[][] getStart() {
        return start;
    }

    /**
     * Creates a new ready to play board
     */
    private void setUp() {
        fillGrid();
        for (int r = 0; r<9; r++) {
            for (int c = 0; c<9; c++) {
                solution[r][c] = current[r][c];
            }
        }
        int attempts = 1; //difficulty
        counter = 1;
        java.util.Random rand = new java.util.Random();
        while (attempts>0) {
            //select a non-empty cell
            int row = rand.nextInt(9);
            int col = rand.nextInt(9);
            while (current[row][col]==0) {
                row = rand.nextInt(9);
                col = rand.nextInt(9);
            }
            int backup = current[row][col];
            current[row][col] = 0;
            //make a copy of the grid
            int[][] copyGrid = new int[9][9];
            for (int r = 0; r<9; r++) {
                for (int c = 0; c< 9; c++) {
                    copyGrid[r][c] = current[r][c];
                }
            }
            counter = 0;
            solveGrid();
            if (counter!=1) {
                current[row][col] = backup;
                attempts -= 1;
            }
        }
    }

    /**
     * Checks to see if the board is completed
     * @return true if the board is completed, false otherwise
     */
    private boolean checkGrid() {
        for (int r = 0; r<9; r++) {
            for (int c = 0; c<9; c++) {
                if (current[r][c] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * @return true if board can be solved, false otherwise
     */
    private boolean solveGrid() {
        int row = 0;
        int col = 0;
        for (int i = 0; i<81; i++) {
            row = i/9;
            col = i%9;
            if (current[row][col] == 0) {
                //check row
                for (int value = 1; value<10; value ++) {
                    boolean found = false;
                    for (int spot: current[row]) {
                        if (spot == value) {
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        //check column
                        for (int r = 0; r<9; r++) {
                            if (current[r][col] == value) {
                                found = true;
                            }
                        }
                        if (!found) {
                            //find square
                            int[][] square = new int[3][3];
                            if (row<3) {
                                if (col<3) {
                                    for (int j = 0; j<3; j++) {
                                        for (int k = 0; k<3; k++) {
                                            square[j][k] = current[j][k];
                                        }
                                    }
                                }
                                else if (col<6) {
                                    for (int j = 0; j<3; j++) {
                                        for (int k = 3; k<6; k++) {
                                            square[j][k%3] = current[j][k];
                                        }
                                    }
                                }
                                else {
                                    for (int j = 0; j<3; j++) {
                                        for (int k = 6; k<9; k++) {
                                            square[j][k%3] = current[j][k];
                                        }
                                    }
                                }
                            }
                            else if (row<6) {
                                if (col<3) {
                                    for (int j = 3; j<6; j++) {
                                        for (int k = 0; k<3; k++) {
                                            square[j%3][k] = current[j][k];
                                        }
                                    }
                                }
                                else if (col<6) {
                                    for (int j = 3; j<6; j++) {
                                        for (int k = 3; k<6; k++) {
                                            square[j%3][k%3] = current[j][k];
                                        }
                                    }
                                }
                                else {
                                    for (int j = 3; j<6; j++) {
                                        for (int k = 6; k<9; k++) {
                                            square[j%3][k%3] = current[j][k];
                                        }
                                    }
                                }
                            }
                            else {
                                if (col<3) {
                                    for (int j = 6; j<9; j++) {
                                        for (int k = 0; k<3; k++) {
                                            square[j%3][k] = current[j][k];
                                        }
                                    }
                                }
                                else if (col<6) {
                                    for (int j = 6; j<9; j++) {
                                        for (int k = 3; k<6; k++) {
                                            square[j%3][k%3] = current[j][k];
                                        }
                                    }
                                }
                                else {
                                    for (int j = 6; j<9; j++) {
                                        for (int k = 6; k<9; k++) {
                                            square[j%3][k%3] = current[j][k];
                                        }
                                    }
                                }
                            }
                            //Check that the value is not already in the square
                            for (int j = 0; j<3; j++) {
                                for (int k = 0; k<3; k++) {
                                    if (square[j][k] == value) {
                                        found = true;
                                        break;
                                    }
                                }
                            }
                            if (!found) {
                                current[row][col] = value;
                                if (checkGrid()) {
                                    counter ++;
                                    break;
                                }
                                else {
                                    if (solveGrid()) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            }
        }
        current[row][col]=0;
        return false;
    }

    /**
     * Fills the board with numbers
     * @return returns true if the board is successfully filled, false otherwise
     */
    private boolean fillGrid() {
        int row = 0;
        int col = 0;
        for (int i = 0; i<81; i++) {
            row = i/9;
            col = i%9;
            if (current[row][col] == 0) {
                int[] numberList = {1,2,3,4,5,6,7,8,9};
                for (int j = 0; i<100; i++) {
                    int rand = (int) (java.lang.Math.random() * 9);
                    int temp = numberList[rand];
                    numberList[rand] = numberList[0];
                    numberList[0] = temp;
                }
                //check row
                for (int value: numberList) {
                    boolean found = false;
                    for (int spot: current[row]) {
                        if (spot == value) {
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        //check column
                        for (int r = 0; r<9; r++) {
                            if (current[r][col] == value) {
                                found = true;
                            }
                        }
                        if (!found) {
                            //find square
                            int[][] square = new int[3][3];
                            if (row<3) {
                                if (col<3) {
                                    for (int j = 0; j<3; j++) {
                                        for (int k = 0; k<3; k++) {
                                            square[j][k] = current[j][k];
                                        }
                                    }
                                }
                                else if (col<6) {
                                    for (int j = 0; j<3; j++) {
                                        for (int k = 3; k<6; k++) {
                                            square[j][k%3] = current[j][k];
                                        }
                                    }
                                }
                                else {
                                    for (int j = 0; j<3; j++) {
                                        for (int k = 6; k<9; k++) {
                                            square[j][k%3] = current[j][k];
                                        }
                                    }
                                }
                            }
                            else if (row<6) {
                                if (col<3) {
                                    for (int j = 3; j<6; j++) {
                                        for (int k = 0; k<3; k++) {
                                            square[j%3][k] = current[j][k];
                                        }
                                    }
                                }
                                else if (col<6) {
                                    for (int j = 3; j<6; j++) {
                                        for (int k = 3; k<6; k++) {
                                            square[j%3][k%3] = current[j][k];
                                        }
                                    }
                                }
                                else {
                                    for (int j = 3; j<6; j++) {
                                        for (int k = 6; k<9; k++) {
                                            square[j%3][k%3] = current[j][k];
                                        }
                                    }
                                }
                            }
                            else {
                                if (col<3) {
                                    for (int j = 6; j<9; j++) {
                                        for (int k = 0; k<3; k++) {
                                            square[j%3][k] = current[j][k];
                                        }
                                    }
                                }
                                else if (col<6) {
                                    for (int j = 6; j<9; j++) {
                                        for (int k = 3; k<6; k++) {
                                            square[j%3][k%3] = current[j][k];
                                        }
                                    }
                                }
                                else {
                                    for (int j = 6; j<9; j++) {
                                        for (int k = 6; k<9; k++) {
                                            square[j%3][k%3] = current[j][k];
                                        }
                                    }
                                }
                            }
                            //Check that the value is not already in the square
                            for (int j = 0; j<3; j++) {
                                for (int k = 0; k<3; k++) {
                                    if (square[j][k] == value) {
                                        found = true;
                                        break;
                                    }
                                }
                            }
                            if (!found) {
                                current[row][col] = value;
                                if (checkGrid()) {
                                    return true;
                                }
                                else {
                                    if (fillGrid()) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            }
        }
        current[row][col]=0;
        return false;
    }

    /**
     * Inserts the user's value into the selected spot if it is valid, calls invalidMove() in SudokuGUI otherwise
     * @param v value to be inserted
     */
    public void insertMove(int v) {
        if (checkMove(v)) {
            current[row][col] = v;
            sudokuGUI.insertNumber(row, col, v);
        }
        else {
            sudokuGUI.invalidMove();
        }
        if (checkGrid()) {
            sudokuGUI.gameEndDialog();
        }
    }

    /**
     * Checks if the given value can be validly placed at the selected spot
     * @param v value to be checked
     * @return true if move is valid, false otherwise
     */
    private boolean checkMove(int v) {
        if (start[row][col] == 0) {
            if (v == 0) {
                if (current[row][col] == 0) {
                    return false;
                }
            }
            else {
                for (int i = 0; i < 9; i++) {
                    if (current[i][col] == v || current[row][i] == v) {
                        return false;
                    }
                }
                for (int r = (row / 3) * 3; r < ((row / 3) * 3) + 3; r++) {
                    for (int c = (col / 3) * 3; c < ((col / 3) * 3) + 3; c++) {
                        if (current[r][c] == v) {
                            return false;
                        }
                    }
                }
            }
        } else {
            return false;
        }
        return true;
    }

    /**
     * Moves the selected spot right by one
     */
    public void right() {
        col = (col+1)%9;
        sudokuGUI.colorLabels(row,col,"right");
    }

    /**
     * Moves the selected spot left by one
     */
    public void left() {
        col = (col+8)%9;
        sudokuGUI.colorLabels(row,col,"left");
    }

    /**
     * Moves the selected spot up by one
     */
    public void up() {
        row = (row+8)%9;
        sudokuGUI.colorLabels(row,col,"up");
    }

    /**
     * Moves the selected spot down by one
     */
    public void down() {
        row = (row+1)%9;
        sudokuGUI.colorLabels(row,col,"down");
    }
}