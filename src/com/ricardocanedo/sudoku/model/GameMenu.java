package com.ricardocanedo.sudoku.model;

public class GameMenu {
    public enum MenuOption {
        NEW_GAME,
        ADD_NUMBER,
        CLEAR_NUMBER,
        EXIT
    }

    private MenuOption selectedOption;

    public MenuOption getSelectedOption() {
        return selectedOption;
    }

    public void setSelectedOption(MenuOption selectedOption) {
        this.selectedOption = selectedOption;
    }

    public void displayMenu() {
        System.out.println("Game Menu:");
        for (MenuOption option : MenuOption.values()) {
            System.out.println("- " + option);
        }
    }
}
