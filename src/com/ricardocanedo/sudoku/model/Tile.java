package com.ricardocanedo.sudoku.model;

public class Tile {
    private Integer value;
    private boolean isFixed;

    public Tile(Integer value, boolean isFixed) {
        this.value = value;
        this.isFixed = isFixed;
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }

    public boolean isFixed() {
        return isFixed;
    }

    public void clear() {
        if (!isFixed) {
            this.value = null;
        }
    }
}