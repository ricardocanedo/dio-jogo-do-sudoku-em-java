package com.ricardocanedo.sudoku.model;

import java.util.Scanner;

public class Game {
    private Board board;
    private GameStatusEnum status;

    private Integer row, col, number;

    private final static Scanner scanner = new Scanner(System.in);

    private final String WELCOME_MESSAGE = "\n" +
            "==========================================\n" +
            "|         Welcome to Sudoku Game!        |\n" +
            "==========================================\n" +
            "\n";

    private final String GOODBYE_MESSAGE = "\n" +
            "==========================================\n" +
            "|           Thanks for playing!          |\n" +
            "==========================================\n" +
            "\n";

    public Game() {
        this.board = new Board();
        this.board.initializeWithPuzzle();
        this.status = GameStatusEnum.IN_PROGRESS;
    }

    public void start() {
        System.out.println(WELCOME_MESSAGE);

        while (status == GameStatusEnum.IN_PROGRESS) {
            board.display();
            makeMove();

            if (status == GameStatusEnum.FINISHED) {
                break;
            }

            if (board.addNumber(row, col, number)) {
                System.out.println("Number added successfully.");
            } else {
                System.out.println("Invalid move. Try again.");
            }

            if (board.isComplete()) {
                status = GameStatusEnum.COMPLETED;
                board.display();
                System.out.println("Congratulations! You've completed the Sudoku puzzle!");
            }
        }

        System.out.println(GOODBYE_MESSAGE);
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

    private void makeMove() {
        System.out.println("Enter your move (row col number) or '0' to quit:");
        System.out.print("> ");
        String input = scanner.nextLine();

        if (input.equalsIgnoreCase("0") || input.equalsIgnoreCase("quit") || input.equalsIgnoreCase("exit")) {
            status = GameStatusEnum.FINISHED;
            return;
        }

        String[] parts = input.split("[\\s,;]+");
        if (parts.length != 3) {
            System.out.println("Invalid input. Please enter row, column and number.");
            makeMove(); // Recursive to try again
            return;
        }

        try {
            this.row = Integer.parseInt(parts[0]);
            this.col = Integer.parseInt(parts[1]);
            this.number = Integer.parseInt(parts[2]);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter numeric values for row, column and number.");
            makeMove(); // Recursive to try again
        }
    }
}
