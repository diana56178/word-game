package com.wordgame.validators;

public interface ValidatesWord {
    void setWord(String word);
    String getWord();
    void validate();
    void setIsValid(boolean isValid);
    boolean getIsValid();
    String getError();
    void setError();
}
