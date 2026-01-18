package com.ricardocanedo.sudoku.model;

public class Game {
    private Board board;
    private GameStatusEnum status;

    private final String WELCOME_MESSAGE = 
        "=======================================\n" +
        "|     Welcome to Sudoku Game!        |\n" +
        "=======================================\n";

    public Game() {
        this.board = new Board();
        this.status = GameStatusEnum.IN_PROGRESS;

        System.out.println(WELCOME_MESSAGE);
    }

    public void start() {
        
    }

    public Board getBoard() {
        return board;
    }

    public GameStatusEnum getStatus() {
        return status;
    }

    public void setStatus(GameStatusEnum status) {
        this.status = status;
    }
}
