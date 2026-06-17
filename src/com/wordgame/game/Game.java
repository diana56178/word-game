package com.wordgame.game;

import com.wordgame.validators.InputValidator;
import com.wordgame.validators.LengthValidator;
import com.wordgame.validators.ValidatesWord;

import java.util.Objects;

public class Game {
    public static final int MAX_LETTER_LENGTH = 18;
    public static final int MIN_WORD_COUNT = 2;

    private int score;
    private String wordsInput;
    private StringBuilder result;

    public void setWordsInput(String wordsInput) {
        this.wordsInput = wordsInput;
    }

    public String getWordsInput() {
        return this.wordsInput;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getScore() {
        return this.score;
    }

    public String play(String wordsInput) {
        this.setWordsInput(wordsInput);
        this.result = new StringBuilder();
        addOutputMessage("Вы ввели: " + wordsInput);

        try {
            this.runGameLogic();
        } catch (Exception e) {
            addOutputMessage(e.getMessage());
        }

        addOutputMessage("Игра закончилась");
        addOutputMessage("Ваш выигрыш составил " + this.getScore());

        return result.toString();
    }

    private void runGameLogic() throws Exception {
        this.runValidation(new InputValidator(this.getWordsInput()));

        String[] words = this.getWordsInput().split(" ");

        if (words.length < MIN_WORD_COUNT) {
            throw new Exception("Необходимо минимум " + MIN_WORD_COUNT + " слова");
        }

        for (String word : words) {
            this.runValidation(new LengthValidator(word, Game.MAX_LETTER_LENGTH));
        }

        String mainWord;
        Word mainWordObject;
        mainWord = words[0];
        mainWordObject = new Word(mainWord);

        for (String word : words) {

            if (Objects.equals(word, mainWord)) {
                continue;
            }

            Word comparableWordObject = new Word(word);

            if (mainWordObject.isRelatedWord(mainWordObject.parseWord(), comparableWordObject.parseWord())) {
                this.setScore(this.getScore() + 1);
            } else {
                addOutputMessage("Неправильное слово: " + word);  // Exception
            }
        }
    }

    private void runValidation(ValidatesWord validator) throws Exception {
        validator.validate();

        if (!validator.getIsValid()) {
            throw new Exception(validator.getError());
        }
    }
    
    private void addOutputMessage(String message)
    {
        result.append(message).append("\n");
        System.out.println(message);
    }
}
