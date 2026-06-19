package com.wordgame.game;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Word {
    private String word;

    public Word(String word) {
        this.setWord(word);
    }

    public void setWord(String word) {
        this.word = word;
    }

    public String getWord() {
        return word;
    }

    public Map<Character, Integer> getLetterCounts() {
        Map<Character, Integer> letterCounts = new HashMap<>();

        for (int i = 0; i < this.getWord().length(); i++) {
            char currentChar = this.getWord().charAt(i);
            letterCounts.put(currentChar, letterCounts.getOrDefault(currentChar, 0) + 1);
        }

        return letterCounts;
    }

    public boolean canBuildFrom(Word sourceWord) {
        Map<Character, Integer> sourceLetterCounts = sourceWord.getLetterCounts();
        Map<Character, Integer> currentLetterCounts = this.getLetterCounts();

        for (Character letter : currentLetterCounts.keySet()) {
            if (!sourceLetterCounts.containsKey(letter)) {
                return false;
            }

            if (sourceLetterCounts.get(letter) < currentLetterCounts.get(letter)) {
                return false;
            }
        }

        return true;
    }

}
