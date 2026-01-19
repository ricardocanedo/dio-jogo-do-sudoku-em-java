package com.ricardocanedo.sudoku.model;

import java.util.Scanner;
import com.ricardocanedo.sudoku.util.MessageManager;

public class Game {
    private Board board;
    private GameStatusEnum status;

    private Integer row, col, number;
    private MessageManager messageManager;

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
        this.messageManager = new MessageManager();
    }

    public void start() {
        System.out.println(WELCOME_MESSAGE);

        while (status == GameStatusEnum.IN_PROGRESS) {
            board.display();
            messageManager.display();
            makeMove();

            if (status == GameStatusEnum.FINISHED) {
                break;
            }

            if (board.addNumber(row, col, number)) {
                messageManager.addMessage("Number added successfully.");
            } else {
                messageManager.addMessage("Invalid move. Try again.");
            }

            if (board.isComplete()) {
                completeGame();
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
            messageManager.addMessage("Invalid input. Please enter row, column and number.");
            messageManager.display();
            makeMove();
            return;
        }

        try {
            this.row = Integer.parseInt(parts[0]);
            this.col = Integer.parseInt(parts[1]);
            this.number = Integer.parseInt(parts[2]);
        } catch (NumberFormatException e) {
            messageManager.addMessage("Invalid input. Please enter numeric values for row, column and number.");
            messageManager.display();
            makeMove();
        }
    }

    private void completeGame() {
        status = GameStatusEnum.COMPLETED;
        board.display();
        messageManager.addMessage("Congratulations! You've completed the Sudoku puzzle!");
        messageManager.display();
    }
}
