package com.ricardocanedo.sudoku.util;

public final class AnsiColors {

    private AnsiColors() {
    }

    // Reset
    public static final String RESET = "\u001B[0m";

    // Colors
    public static final String BLACK = "\u001B[30m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";

    // Bold
    public static final String BOLD = "\u001B[1m";

    // Background colors
    public static final String BG_BLACK = "\u001B[40m";
    public static final String BG_RED = "\u001B[41m";
    public static final String BG_GREEN = "\u001B[42m";
    public static final String BG_YELLOW = "\u001B[43m";
    public static final String BG_BLUE = "\u001B[44m";
    public static final String BG_PURPLE = "\u001B[45m";
    public static final String BG_CYAN = "\u001B[46m";
    public static final String BG_WHITE = "\u001B[47m";

    /**
     * Formats a value for display on the board
     * 
     * @param value   The value to be formatted
     * @param isFixed Whether it's a fixed position
     * @return Formatted string with colors
     */
    public static String formatTileValue(Integer value, boolean isFixed) {
        if (value == null) {
            return " ";
        }

        if (isFixed) {
            return BOLD + CYAN + value + RESET;
        } else {
            return GREEN + value + RESET;
        }
    }
}
