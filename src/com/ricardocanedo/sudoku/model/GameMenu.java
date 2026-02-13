package com.ricardocanedo.sudoku.model;

import com.ricardocanedo.sudoku.util.AnsiColors;

public class GameMenu {
    public enum MenuOption {
        NEW_GAME("Start a new game"),
        HELP("Show help and instructions"),
        EXIT("Exit the game");

        private final String description;

        MenuOption(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    private MenuOption selectedOption;

    public MenuOption getSelectedOption() {
        return selectedOption;
    }

    public void setSelectedOption(MenuOption selectedOption) {
        this.selectedOption = selectedOption;
    }

    public String displayInstructions() {
        return "\n================== HOW TO PLAY ==================\n" +
                "• Legend:\n" +
                "  - " + AnsiColors.BOLD + AnsiColors.CYAN + "Cyan/Blue numbers" + AnsiColors.RESET +
                ": Fixed positions (original puzzle)\n" +
                "  - " + AnsiColors.GREEN + "Green numbers" + AnsiColors.RESET +
                ": Your entries\n" +
                "\n" +
                "• Enter moves as: row col number\n" +
                "  Example: 0 0 5 (places 5 at row 0, column 0)\n" +
                "\n" +
                "• To clear a cell: row col x\n" +
                "  Example: 0 0 x (clears row 0, column 0)\n" +
                "  Note: You cannot clear fixed positions!\n" +
                "\n" +
                "• Commands:\n" +
                "  - Type 'help' or 'menu' to see this menu\n" +
                "  - Type 'new' to start a new game\n" +
                "  - Type 'exit' or 'quit' to exit\n" +
                "=================================================\n";
    }
}
