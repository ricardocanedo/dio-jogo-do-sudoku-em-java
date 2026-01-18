package com.ricardocanedo.sudoku.model;

public enum GameStatusEnum {
    IN_PROGRESS("Game in progress"),
    COMPLETED("Game completed"),
    INCOMPLETE("Game incomplete");

    private final String description;

    GameStatusEnum(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
