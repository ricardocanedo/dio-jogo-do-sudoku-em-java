package com.ricardocanedo.sudoku.model;

import com.ricardocanedo.sudoku.util.AnsiColors;
import com.ricardocanedo.sudoku.util.BoardTemplate;

public class Board {
    private final Tile[][] tiles;
    private final int SIZE = 9;

    public Board() {
        tiles = new Tile[SIZE][SIZE];

        // Initialize the board with empty tiles
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                tiles[i][j] = new Tile(null, false);
            }
        }
    }

    public Tile getTile(int row, int col) {
        return tiles[row][col];
    }

    public void setTile(int row, int col, Integer value, boolean isFixed) {
        tiles[row][col] = new Tile(value, isFixed);
    }

    public void clearTile(int row, int col) {
        tiles[row][col].clear();
    }

    public void display() {
        Object[] values = new Object[81];
        int index = 0;

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                Integer value = tiles[i][j].getValue();
                boolean isFixed = tiles[i][j].isFixed();
                values[index++] = AnsiColors.formatTileValue(value, isFixed);
            }
        }

        System.out.printf(BoardTemplate.BOARD_TEMPLATE, values);
    }

    public boolean addNumber(int row, int col, String playerInput) {
        int number;
        try {
            number = Integer.parseInt(playerInput);
        } catch (NumberFormatException e) {
            return false;
        }

        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
            return false;
        }

        if (number < 1 || number > 9) {
            return false;
        }

        if (tiles[row][col].isFixed()) {
            return false;
        }

        if (isValidMove(row, col, number)) {
            tiles[row][col].setValue(number);
            return true;
        }

        return false;
    }

    public boolean clearNumber(int row, int col) {
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
            return false;
        }

        if (tiles[row][col].isFixed()) {
            return false;
        }

        tiles[row][col].clear();
        return true;
    }

    private boolean isValidMove(int row, int col, int number) {
        // Check row
        for (int j = 0; j < SIZE; j++) {
            if (j != col && tiles[row][j].getValue() != null && tiles[row][j].getValue() == number) {
                return false;
            }
        }

        // Check column
        for (int i = 0; i < SIZE; i++) {
            if (i != row && tiles[i][col].getValue() != null && tiles[i][col].getValue() == number) {
                return false;
            }
        }

        // Check 3x3 box
        int boxRow = (row / 3) * 3;
        int boxCol = (col / 3) * 3;
        for (int i = boxRow; i < boxRow + 3; i++) {
            for (int j = boxCol; j < boxCol + 3; j++) {
                if ((i != row || j != col) && tiles[i][j].getValue() != null && tiles[i][j].getValue() == number) {
                    return false;
                }
            }
        }

        return true;
    }

    public boolean isComplete() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (tiles[i][j].getValue() == null) {
                    return false;
                }
            }
        }
        return true;
    }

    public void initializeWithPuzzle() {
        // Easy puzzle example
        int[][] puzzle = {
                { 5, 3, 0, 0, 7, 0, 0, 0, 0 },
                { 6, 0, 0, 1, 9, 5, 0, 0, 0 },
                { 0, 9, 8, 0, 0, 0, 0, 6, 0 },
                { 8, 0, 0, 0, 6, 0, 0, 0, 3 },
                { 4, 0, 0, 8, 0, 3, 0, 0, 1 },
                { 7, 0, 0, 0, 2, 0, 0, 0, 6 },
                { 0, 6, 0, 0, 0, 0, 2, 8, 0 },
                { 0, 0, 0, 4, 1, 9, 0, 0, 5 },
                { 0, 0, 0, 0, 8, 0, 0, 7, 9 }
        };

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (puzzle[i][j] != 0) {
                    tiles[i][j] = new Tile(puzzle[i][j], true);
                }
            }
        }
    }
}
