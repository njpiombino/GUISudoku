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

    public SudokuPuzzle(SudokuGUI s) {
        sudokuGUI = s;

        setUp();
        for (int r = 0; r<9; r++) {
            for (int c = 0; c<9; c++) {
                start[r][c] = current[r][c];
            }
        }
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

    public void printBoard(int[][] arr) {
        System.out.println("    A  B  C   D  E  F   G  H  I");
        System.out.println("  +-----------------------------+");
        System.out.println("  |         |         |         |");
        System.out.println(("A | "+arr[0][0]+"  "+arr[0][1]+"  "+arr[0][2]+" | "+arr[0][3]+"  "+arr[0][4]+"  "+arr[0][5]+" | "+arr[0][6]+"  "+arr[0][7]+"  "+arr[0][8]+" | ").replace("0"," "));
        System.out.println("  |         |         |         |");
        System.out.println(("B | "+arr[1][0]+"  "+arr[1][1]+"  "+arr[1][2]+" | "+arr[1][3]+"  "+arr[1][4]+"  "+arr[1][5]+" | "+arr[1][6]+"  "+arr[1][7]+"  "+arr[1][8]+" | ").replace("0"," "));
        System.out.println("  |         |         |         |");
        System.out.println(("C | "+arr[2][0]+"  "+arr[2][1]+"  "+arr[2][2]+" | "+arr[2][3]+"  "+arr[2][4]+"  "+arr[2][5]+" | "+arr[2][6]+"  "+arr[2][7]+"  "+arr[2][8]+" | ").replace("0"," "));
        System.out.println("  |         |         |         |");
        System.out.println("  +-----------------------------+");
        System.out.println("  |         |         |         |");
        System.out.println(("D | "+arr[3][0]+"  "+arr[3][1]+"  "+arr[3][2]+" | "+arr[3][3]+"  "+arr[3][4]+"  "+arr[3][5]+" | "+arr[3][6]+"  "+arr[3][7]+"  "+arr[3][8]+" | ").replace("0"," "));
        System.out.println("  |         |         |         |");
        System.out.println(("E | "+arr[4][0]+"  "+arr[4][1]+"  "+arr[4][2]+" | "+arr[4][3]+"  "+arr[4][4]+"  "+arr[4][5]+" | "+arr[4][6]+"  "+arr[4][7]+"  "+arr[4][8]+" | ").replace("0"," "));
        System.out.println("  |         |         |         |");
        System.out.println(("F | "+arr[5][0]+"  "+arr[5][1]+"  "+arr[5][2]+" | "+arr[5][3]+"  "+arr[5][4]+"  "+arr[5][5]+" | "+arr[5][6]+"  "+arr[5][7]+"  "+arr[5][8]+" | ").replace("0"," "));
        System.out.println("  |         |         |         |");
        System.out.println("  +-----------------------------+");
        System.out.println("  |         |         |         |");
        System.out.println(("G | "+arr[6][0]+"  "+arr[6][1]+"  "+arr[6][2]+" | "+arr[6][3]+"  "+arr[6][4]+"  "+arr[6][5]+" | "+arr[6][6]+"  "+arr[6][7]+"  "+arr[6][8]+" | ").replace("0"," "));
        System.out.println("  |         |         |         |");
        System.out.println(("H | "+arr[7][0]+"  "+arr[7][1]+"  "+arr[7][2]+" | "+arr[7][3]+"  "+arr[7][4]+"  "+arr[7][5]+" | "+arr[7][6]+"  "+arr[7][7]+"  "+arr[7][8]+" | ").replace("0"," "));
        System.out.println("  |         |         |         |");
        System.out.println(("I | "+arr[8][0]+"  "+arr[8][1]+"  "+arr[8][2]+" | "+arr[8][3]+"  "+arr[8][4]+"  "+arr[8][5]+" | "+arr[8][6]+"  "+arr[8][7]+"  "+arr[8][8]+" | ").replace("0"," "));
        System.out.println("  |         |         |         |");
        System.out.println("  +-----------------------------+");
    }

    public void setUp() {
        fillGrid();
        for (int r = 0; r<9; r++) {
            for (int c = 0; c<9; c++) {
                solution[r][c] = current[r][c];
            }
        }
        int attempts = 4;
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

    public boolean checkGrid() {
        for (int r = 0; r<9; r++) {
            for (int c = 0; c<9; c++) {
                if (current[r][c] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean solveGrid() {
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

    public boolean fillGrid() {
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

    public void insertMove(int v) {
        if (checkMove(v)) {
            current[row][col] = v;
            sudokuGUI.insertNumber(row, col, v);
        }
        else {
            sudokuGUI.invalidMove();
        }
    }

    public boolean checkMove(int v) {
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

    public void right() {
        col = (col+1)%9;
        sudokuGUI.changeSpot(row,col,"right");
    }

    public void left() {
        col = (col+8)%9;
        sudokuGUI.changeSpot(row,col,"left");
    }

    public void up() {
        row = (row+8)%9;
        sudokuGUI.changeSpot(row,col,"up");
    }

    public void down() {
        row = (row+1)%9;
        sudokuGUI.changeSpot(row,col,"down");
    }
}