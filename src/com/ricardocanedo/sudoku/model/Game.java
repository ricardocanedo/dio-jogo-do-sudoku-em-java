package com.ricardocanedo.sudoku.model;

import java.util.Scanner;

public class Game {
    private Board board;
    private GameStatusEnum status;

    private final static Scanner scanner = new Scanner(System.in);

    private final String WELCOME_MESSAGE = 
        "\n"+
        "==========================================\n" +
        "|         Welcome to Sudoku Game!        |\n" +
        "==========================================\n" +
        "\n";

    private final String GOODBYE_MESSAGE = 
        "\n"+
        "==========================================\n" +
        "|           Thanks for playing!          |\n" +
        "==========================================\n" +
        "\n";

    public Game() {
        this.board = new Board();
        this.board.initializeWithPuzzle();
        this.status = GameStatusEnum.IN_PROGRESS;

        System.out.println(WELCOME_MESSAGE);
    }

    public void start() {
        while(status == GameStatusEnum.IN_PROGRESS) {
            board.display();
            System.out.println("Enter your move (row col number) or '0' to quit:");
            System.out.print("> ");
            String input = scanner.nextLine();

            if(input.equalsIgnoreCase("0") || input.equalsIgnoreCase("quit") || input.equalsIgnoreCase("exit")) {
                System.out.println(GOODBYE_MESSAGE);
                break;
            }

            String[] parts = input.split("[\\s,;]+");
            if(parts.length != 3) {
                System.out.println("Invalid input. Please enter row, column and number.");
                continue;
            }

            try {
                int row = Integer.parseInt(parts[0]);
                int col = Integer.parseInt(parts[1]);
                int number = Integer.parseInt(parts[2]);

                if(board.addNumber(row, col, number)) {
                    System.out.println("Number added successfully.");
                } else {
                    System.out.println("Invalid move. Try again.");
                }

                if(board.isComplete()) {
                    status = GameStatusEnum.COMPLETED;
                    board.display();
                    System.out.println("Congratulations! You've completed the Sudoku puzzle!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numeric values for row, column and number.");
            }
        }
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
