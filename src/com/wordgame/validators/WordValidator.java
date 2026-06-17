package com.wordgame.validators;

abstract public class WordValidator implements ValidatesWord {
    public String word;
    public String error;
    public boolean isValid;

    @Override
    public String getWord() {
        return word;
    }

    @Override
    public void setWord(String word) {
        this.word = word;
    }

    @Override
    public void setIsValid(boolean isValid) {
        this.isValid = isValid;
    }

    @Override
    public boolean getIsValid() {
        return this.isValid;
    }

    @Override
    public String getError() {
        return error;
    }
}
