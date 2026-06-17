package com.wordgame.validators;

public class LengthValidator extends WordValidator implements ValidatesWord
{
    private int maxWordLength;
    public LengthValidator(String word, int maxWordLength)
    {
        this.setWord(word);
        this.setMaxWordLength(maxWordLength);
    }

    @Override
    public void setError() {
        this.error = "Первое слово не должно быть длиннее " + this.getMaxWordLength() +  " символов!";
    }


    private void setMaxWordLength(int length)
    {
        this.maxWordLength = length;
    }

    private int getMaxWordLength()
    {
        return this.maxWordLength;
    }

    @Override
    public void validate()
    {
        String currentWord = this.getWord();

        if (currentWord.length() > this.getMaxWordLength()) {
            this.setError();
            this.setIsValid(false);
        } else {
            this.setIsValid(true);
        }
    }
}
