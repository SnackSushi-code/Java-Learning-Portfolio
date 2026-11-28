/********************************************************
* Filename: Lab06_ScrambleGame_Fernandez.java
* Author: Nicholas Fernandez
* Created: 2/18/2026
* Modified: 2/19/2026
* Purpose: Main Game for the Scranble Game that uses the Word and WordList classes to load words from a file, scramble them, and allow the user to guess the original word.
* Attributes: private Lab06_WordList_Fernandez wordList
* Methods: private boolean loadWords(String filename), private boolean checkAgain (Scanner scramble, String prompt), public void playScrambleGame(), public static void main(String[] args)
*********************************************************/
import java.io.File;
import java.util.Scanner;
public class Lab06_ScrambleGame_Fernandez
{
    private  Lab06_WordList_Fernandez wordList;

    public Lab06_ScrambleGame_Fernandez()
    {
        wordList = new Lab06_WordList_Fernandez();
    }

    public boolean loadWords(String filename)
    {
        try
        {
            File file = new File(filename);
            Scanner scramble = new Scanner(file);

            while (scramble.hasNextLine())
            {
                String line = scramble.nextLine().trim();
                
                Lab06_Word_Fernandez Word = new Lab06_Word_Fernandez(line);
                wordList.addWord(Word);
            }
            scramble.close();
            return true;
         }
         catch (Exception e)
         {
            return false;
         }
    }

    public boolean checkAgain (Scanner scramble, String prompt)
    {
        System.out.print(prompt);
        String response = scramble.nextLine();

        if (response.length() == 0)
        {
            return true;
        }

        char first = response.charAt(0);
        return first == 'Y' || first == 'y';
    }

    public void playScrambleGame()
    {
        Scanner scramble = new Scanner(System.in);
        
        Lab06_Word_Fernandez WordObj = wordList.getRandomWord();

        if (WordObj == null)
        {
            System.out.println("No words available to play.");
            return;
        }

        String originalWord = WordObj.getWord();
        String scrambledWord = WordObj.getScrambledWord();

        boolean guess = true;

        while(guess)
        {
            System.out.println("Scrambled Word: " + scrambledWord);
            System.out.print("Enter your guess: ");
            String userGuess = scramble.nextLine();
            if (userGuess.equalsIgnoreCase(originalWord))
            {
                System.out.println("Correct!");
                guess = false;
            }
            else
            {
                guess = checkAgain(scramble, "Guess Again? (y/n): ");

            }
        }

        System.out.println("The word was: " + originalWord);
    }

    public static void main(String[] args) {

        Lab06_ScrambleGame_Fernandez game = new Lab06_ScrambleGame_Fernandez();

        if (game.loadWords("RandomWords.txt")) {
            game.playScrambleGame();
        } else {
            System.out.println("Error loading file.");
        }
    }
    
}