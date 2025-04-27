package edu.wm.cs.cs301.sudoku.controller;

import edu.wm.cs.cs301.sudoku.model.SudokuPuzzle;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class SudokuController extends KeyAdapter {

    private SudokuPuzzle puzzle;

    public SudokuController(SudokuPuzzle s) {
        puzzle = s;
    }

    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                puzzle.up();
                break;
            case KeyEvent.VK_DOWN:
                puzzle.down();
                break;
            case KeyEvent.VK_RIGHT:
                puzzle.right();
                break;
            case KeyEvent.VK_LEFT:
                puzzle.left();
                break;

        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        if (e.getID() == KeyEvent.KEY_TYPED) {
            switch (e.getKeyChar()) {
                case KeyEvent.VK_0:
                case KeyEvent.VK_NUMPAD0:
                    puzzle.insertMove(0);
                    break;
                case KeyEvent.VK_1:
                case KeyEvent.VK_NUMPAD1:
                    puzzle.insertMove(1);
                    break;
                case KeyEvent.VK_2:
                case KeyEvent.VK_NUMPAD2:
                    puzzle.insertMove(2);
                    break;
                case KeyEvent.VK_3:
                case KeyEvent.VK_NUMPAD3:
                    puzzle.insertMove(3);
                    break;
                case KeyEvent.VK_4:
                case KeyEvent.VK_NUMPAD4:
                    puzzle.insertMove(4);
                    break;
                case KeyEvent.VK_5:
                case KeyEvent.VK_NUMPAD5:
                    puzzle.insertMove(5);
                    break;
                case KeyEvent.VK_6:
                case KeyEvent.VK_NUMPAD6:
                    puzzle.insertMove(6);
                    break;
                case KeyEvent.VK_7:
                case KeyEvent.VK_NUMPAD7:
                    puzzle.insertMove(7);
                    break;
                case KeyEvent.VK_8:
                case KeyEvent.VK_NUMPAD8:
                    puzzle.insertMove(8);
                    break;
                case KeyEvent.VK_9:
                case KeyEvent.VK_NUMPAD9:
                    puzzle.insertMove(9);
                    break;
            }
        }
    }
}
