package edu.wm.cs.cs301.sudoku;

import edu.wm.cs.cs301.sudoku.model.SudokuPuzzle;
import edu.wm.cs.cs301.sudoku.view.SudokuGUI;
import edu.wm.cs.cs301.sudoku.view.SudokuInstructions;

public class Main {
    public static void main(String[] args) {
        SudokuGUI gui = new SudokuGUI(new SudokuPuzzle());
        SudokuInstructions.showInstructions();
    }
}