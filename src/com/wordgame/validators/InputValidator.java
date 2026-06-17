package com.wordgame.validators;

public class InputValidator extends WordValidator implements ValidatesWord {
    public InputValidator(String enteredWord) {
        this.setWord(enteredWord);
    }

    @Override
    public void setError() {
        this.error = "Ошибка валидации. Введите слово на русском";
    }

    private boolean isRussianWord() {
        String word = this.getWord();

        if (word == null || word.isEmpty()) {
            return false;
        }
        return word.matches("[а-яА-ЯёЁ\\s]*");
    }

    @Override
    public void validate() {
        String word = this.getWord();

        if (word == null || word.isEmpty() || !this.isRussianWord()) {
            this.setError();
            this.setIsValid(false);
        } else {
            this.setIsValid(true);
        }
    }
}
