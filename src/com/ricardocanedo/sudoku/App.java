package com.ricardocanedo.sudoku;

import com.ricardocanedo.sudoku.model.Game;

public class App {

    private Game game = new Game();

    public static void main(String[] args) throws Exception {
        App app = new App();
        app.game.start();
    }
}
