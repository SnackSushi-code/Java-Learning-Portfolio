import java.util.Scanner;

public class ParseSentenceSec2 {
    public static void main(String[] args) {
        ParseSentenceSec2 ps = new ParseSentenceSec2();
        ps.runApp();
    }

    public void runApp()
    {
        Scanner scan =  new Scanner(System.in);
        DictionarySec2 dictionary = new DictionarySec2();
        getSentenceFromUser(scan, dictionary);
        displayDictionary(dictionary);
        scan.close();

    }//end main

    public void getSentenceFromUser(Scanner scan, DictionarySec2 dictionary)
    {
        System.out.print("Enter a sentence or just press enter: ");
        String sentence = scan.nextLine();
        while(!sentence.isBlank())
        {
            sentence = cleanUpSentence(sentence);
            breakUpSentence(sentence, dictionary);
            System.out.print("Enter a sentence or just press enter: ");
            sentence = scan.nextLine();
           
        }
    }
    public String cleanUpSentence(String sentence)
    {
        String cleanSent = "";
        for(int i = 0; i < sentence.length(); i++)
        {
            char character = sentence.charAt(i);
            if(character >= 'a' && character <= 'z')
            {
                cleanSent += character;
            }
            else if (character >= 'A' && character <= 'Z')
            {
                cleanSent += character;
            }
            else if (character >= '0' && character <= '9')
            {
                cleanSent += character;
            }
            else if (character == ' ' || character == '\'')
            {
                cleanSent += character;
            }
        }
        return cleanSent;
    }
    
    public void breakUpSentence(String sentence, DictionarySec2 dictionary)
    {
        while(!sentence.isEmpty())
        {
            String wordStr = "";
            int posOfSpace = sentence.indexOf(" ");
            if(posOfSpace == -1) //no more spaces 
            {
                wordStr = sentence;
                sentence = "";
            }
            else
            {
                wordStr = sentence.substring(0, posOfSpace);
                sentence = sentence.substring(posOfSpace + 1);
            }
            WordSec2 wordInDictionary = dictionary.findWord(wordStr);
            if (wordInDictionary != null)
            {
                wordInDictionary.incrementCount();
            }
            else
            {
                WordSec2 newWord = new WordSec2(wordStr);
                dictionary.addWord(newWord);
            }
            
        }
    }

    public void displayDictionary(DictionarySec2 dictionary)
    {
        System.out.println("Contents of Dictionary");
        for(int i = 0; i < dictionary.getNumberOfWords(); i++)
        {
            WordSec2 word = dictionary.getWordByPosition(i);
            System.out.printf("%s (%d)\n", word.getWord(), word.getWordCount());
        }
    }
}//end class
