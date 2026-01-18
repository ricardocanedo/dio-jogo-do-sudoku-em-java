package com.ricardocanedo.sudoku.model;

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
}
