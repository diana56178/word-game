package com.wordgame.game;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Word {
    private String word;
    Word(String word) {
        this.setWord(word);
    }

    public void setWord(String word) {
        this.word = word;
    }

    public String getWord() {
        return word;
    }

    public Map<Character, Integer> parseWord() {
        Map<Character, Integer> letterCounts = new HashMap<>();
        for (int i = 0; i < this.getWord().length(); i++) {
            char currentChar = this.getWord().charAt(i);
            letterCounts.put(currentChar, letterCounts.getOrDefault(currentChar, 0) + 1);
        }

        return letterCounts;
    }

    public boolean isRelatedWord(Map<Character, Integer> initialDict, Map<Character, Integer> testDict) {
        boolean isValid = true;
        Set<Character> keysFirst = initialDict.keySet();
        Set<Character> keysTest = testDict.keySet();

        for (Character letter : keysTest) {
            if (!keysFirst.contains(letter)) {
                isValid = false;
                break;
            }

            if (initialDict.get(letter) < testDict.get(letter)) {
                isValid = false;
                break;
            }
        }

        return isValid;
    }

}
