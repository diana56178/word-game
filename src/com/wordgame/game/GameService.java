package com.wordgame.game;

import com.wordgame.validators.InputValidator;
import com.wordgame.validators.LengthValidator;
import com.wordgame.validators.ValidatesWord;

import java.util.Map;
import java.util.Objects;

public class GameService {
    public static final int MAX_LETTER_LENGTH = 18;
    public static final int MIN_WORD_COUNT = 2;

    public GameResult play(String wordsInput) {
        GameResult result = new GameResult();

        result.addMessage("Вы ввели: " + wordsInput);

        try {
            runGameLogic(wordsInput, result);

            result.addMessage("Игра закончилась");
            result.addMessage("Ваш выигрыш составил " + result.getScore());
        } catch (Exception e) {
            result.setSuccess(false);
            result.addMessage("Ошибка: " + e.getMessage());
        }

        return result;
    }

    private void runGameLogic(String wordsInput, GameResult result) throws Exception {
        String normalizedInput = wordsInput.trim().toLowerCase();

        runValidation(new InputValidator(normalizedInput));

        String[] words = normalizedInput.split("\\s");

        if (words.length < MIN_WORD_COUNT) {
            throw new Exception("Необходимо минимум " + MIN_WORD_COUNT + " слова");
        }

        for (String word : words) {
            runValidation(new LengthValidator(word, GameService.MAX_LETTER_LENGTH));
        }

        String mainWord = words[0];
        Word mainWordObject = new Word(mainWord);
        Map<Character, Integer> mainWordLetters = mainWordObject.parseWord();

        for (String word : words) {
            if (Objects.equals(word, mainWord)) {
                continue;
            }

            Word comparableWordObject = new Word(word);
            Map<Character, Integer> comparableWordLetters = comparableWordObject.parseWord();

            if (mainWordObject.isRelatedWord(mainWordLetters, comparableWordLetters)) {
                result.increaseScore();
                result.addValidWord(word);
                result.addMessage("Правильное слово: " + word);
            } else {
                result.addInvalidWord(word);
                result.addMessage("Неправильное слово: " + word);
            }
        }

    }

    private void runValidation(ValidatesWord validator) throws Exception {
        validator.validate();

        if (!validator.getIsValid()) {
            throw new Exception(validator.getError());
        }
    }
}
