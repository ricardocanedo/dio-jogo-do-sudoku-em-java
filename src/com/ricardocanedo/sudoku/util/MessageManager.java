package com.ricardocanedo.sudoku.util;

import java.util.ArrayList;
import java.util.List;

public class MessageManager {
    private List<String> messageBuffer;

    public MessageManager() {
        this.messageBuffer = new ArrayList<>();
    }

    public void addMessage(String message) {
        messageBuffer.add(message);
    }

    public void display() {
        if (!messageBuffer.isEmpty()) {
            System.out.println();
            for (String message : messageBuffer) {
                System.out.println(message);
            }
            System.out.println();
            clear();
        }
    }

    public void clear() {
        messageBuffer.clear();
    }

    public boolean hasMessages() {
        return !messageBuffer.isEmpty();
    }
}
