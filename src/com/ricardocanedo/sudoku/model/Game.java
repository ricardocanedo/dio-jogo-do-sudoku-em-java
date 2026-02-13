package com.ricardocanedo.sudoku.model;

import java.util.List;
import java.util.Scanner;
import com.ricardocanedo.sudoku.util.MessageManager;

public class Game {
    private Board board;
    private GameStatusEnum status;
    private GameMenu menu;

    private Integer row, col;
    private String playerInput;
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

    private final List<String> exitOptions = List.of("exit", "quit");
    private final List<String> instructionOptions = List.of("i", "instruction", "instructions", "h", "help", "menu");

    public Game() {
        this.board = new Board();
        this.board.initializeWithPuzzle();
        this.status = GameStatusEnum.IN_PROGRESS;
        this.messageManager = new MessageManager();
        this.menu = new GameMenu();
    }

    public void start() {
        System.out.println(WELCOME_MESSAGE);

        while (status == GameStatusEnum.IN_PROGRESS) {
            board.display();
            messageManager.display();

            getCommand();

            if (status == GameStatusEnum.FINISHED) {
                break;
            }

            makeMove();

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

    private void getCommand() {
        System.out.println("Enter your move: row, col, number. Enter 'i' to instructions.");
        System.out.print("> ");
        String input = scanner.nextLine();

        if (exitOptions.contains(input.toLowerCase())) {
            status = GameStatusEnum.FINISHED;
            return;
        }

        if (instructionOptions.contains(input.toLowerCase())) {
            messageManager.addMessage(menu.displayInstructions());
            return;
        }

        String[] parts = input.split("[\\s,;]+");
        if (parts.length != 3) {
            messageManager.addMessage("Invalid input. Please enter row, column and number");
            return;
        }

        try {
            this.row = Integer.parseInt(parts[0]);
            this.col = Integer.parseInt(parts[1]);
            this.playerInput = parts[2];
        } catch (NumberFormatException e) {
            messageManager.addMessage("Invalid input. Please enter numeric values for row, column and number");
            return;
        }
    }

    private void makeMove() {
        if (row == null || col == null || playerInput == null) {
            return;
        }

        // check if is trying to modify a fixed position
        if (board.getTile(row, col).isFixed()) {
            messageManager.addMessage(String.format(
                "Cannot modify cell at (%d, %d). This is a fixed position from the original puzzle!",
                row, col
            ));
            return;
        }

        if (playerInput.equalsIgnoreCase("x")) {
            boolean cleared = board.clearNumber(row, col);
            if (cleared) {
                messageManager.addMessage(String.format("Cleared cell at (%d, %d).", row, col));
            } else {
                messageManager.addMessage(String.format(
                    "Cannot clear cell at (%d, %d). Invalid position or fixed cell.",
                    row, col
                ));
            }
            return;
        }

        boolean success = board.addNumber(row, col, playerInput);
        if (success) {
            messageManager.addMessage(String.format("Placed %s at (%d, %d).", playerInput, row, col));
        } else {
            messageManager.addMessage(String.format(
                "Cannot place %s at (%d, %d). Invalid move.", 
                playerInput, row, col
            ));
        }
    }

    private void completeGame() {
        status = GameStatusEnum.COMPLETED;
        board.display();
        messageManager.addMessage("Congratulations! You've completed the Sudoku puzzle!");
        messageManager.display();
    }
}
