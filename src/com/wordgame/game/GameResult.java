package com.wordgame.game;

import java.util.ArrayList;
import java.util.List;

public class GameResult {
    private boolean success;
    private int score;
    private List<String> messages;
    private List<String> validWords;
    private List<String> invalidWords;

    public GameResult() {
        this.success = true;
        this.score = 0;
        this.messages = new ArrayList<>();
        this.validWords = new ArrayList<>();
        this.invalidWords = new ArrayList<>();
    }

    public boolean isSuccess() {
        return success;
    }

    public int getScore() {
        return score;
    }

    public List<String> getMessages() {
        return messages;
    }

    public List<String> getValidWords() {
        return validWords;
    }

    public List<String> getInvalidWords() {
        return  invalidWords;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void addMessage(String message) {
        this.messages.add(message);
    }

    public void addValidWord(String word) {
        this.validWords.add(word);
    }

    public void addInvalidWord(String word) {
        this.invalidWords.add(word);
    }

    public void increaseScore() {
        this.score++;
    }

    public String getFormattedMessage() {
        StringBuilder result = new StringBuilder();

        for (String message : messages) {
            result.append(message).append("\n");
        }

        return result.toString();
    }
}
