/********************************************************
* Filename: Lab06_WordList_Fernandez.java
* Author: Nicholas Fernandez
* Created: 2/18/2026
* Modified: 2/19/2026
* Purpose: Holds all valid words for the Scramble Game, allows adding new words and retrieving a random word from the list.
* Attributes: private ArrayList<Lab06_Word_Fernandez> wordList
* Methods: public void addWord(Lab06_Word_Fernandez Word), public Lab06_Word_Fernandez getRandomWord(), public int size()   
*********************************************************/
import java.util.ArrayList;
import java.util.Random;

public class Lab06_WordList_Fernandez {
    private ArrayList<Lab06_Word_Fernandez> wordList;
    public Lab06_WordList_Fernandez()
    {
        wordList = new ArrayList<>();
    }

    public void addWord(Lab06_Word_Fernandez Word)
    {
        if(Word != null && Word.isValidWord())
        {
            wordList.add(Word);
        }
    }


    public Lab06_Word_Fernandez getRandomWord()
    {
        if(wordList.size() == 0)
        {
            return null;
        }
        Random RNG = new Random();
        int index = RNG.nextInt(wordList.size());
        return wordList.get(index);
    }   

    public int size()
    {
        return wordList.size();
    }
}