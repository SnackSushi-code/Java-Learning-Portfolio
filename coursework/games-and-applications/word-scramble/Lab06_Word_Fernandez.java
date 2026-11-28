/********************************************************
* Filename: Lab06_Word_Fernandez.java
* Author: Nicholas Fernandez
* Created: 2/18/2026
* Modified: 2/19/2026
* Purpose: Checks if the word is valid, scrambles the word, and provides access to the original word and its length.
* Attributes: private String Word, private boolean isValid
* Methods: public Lab06_Word_Fernandez(String word), public String getScrambledWord(), public Boolean isValidWord(), public String getWord(), public int getLength(), public String toString()
*********************************************************/

import java.util.Random;
public class Lab06_Word_Fernandez {
    private String Word; 
    private boolean isValid;
    
    public Lab06_Word_Fernandez(String word)
    {
        if (word != null && word.trim().length() > 0) 
        {
            this.Word = word;
            this.isValid = true;
        } else {
            this.Word = "*";
            this.isValid = false;
        }
    }


    public String getScrambledWord()
    {
        if (!isValidWord()) {
            return Word;
        }
        
        if(Word.length() <= 1) {
            return Word;
        }

        char[] chars = Word.toCharArray();
        Random RNG = new Random();

        String Scrambled = Word;
        int Safe = 0; 

        while (Scrambled.equals(Word) && Safe < 100) {
            for (int i = chars.length - 1; i > 0; i--) {
                int j = RNG.nextInt(i + 1);
                char temp = chars[i];
                chars[i] = chars[j];
                chars[j] = temp;
            }
            Scrambled = new String(chars);
            Safe++;
        }
        return Scrambled;
    }

    public Boolean isValidWord()
    {
        return isValid;
    }

    public String getWord()
    {
        return Word;
    }

    public int getLength()
    {
        return Word.length();
    }

    public String toString() {
        return "Word: " + Word + " (Length: " + getLength() + ")";
    }
}
