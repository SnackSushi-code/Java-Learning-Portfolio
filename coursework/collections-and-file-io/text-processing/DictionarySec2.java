
import java.util.ArrayList;
import java.util.Dictionary;

//store words 
public class DictionarySec2 {
    private ArrayList<WordSec2> words;

    public DictionarySec2()
    {
        words = new ArrayList<WordSec2>();
    }
    public int getNumberOfWords(){return words.size();}

    //For the sake of this exercise, major error checking 
    //Will not be implemented.
    public void addWord(WordSec2 word)
    {
        if(word == null)
        {
            return;
        }
        //There should be more robust error checking done here. 
        words.add(word);
    }
    public WordSec2 findWord(String wordStr)
    {
        //enhanced for loop
        for(WordSec2 word: words)
        {
            if (word.getWord().equalsIgnoreCase(wordStr))
            {
                return word;
            }
        }
        return null;
    }

    public WordSec2 getWordByPosition(int index)
    {
        if(index < 0 || index >= words.size())
        {
            return null;
        }
        return words.get(index);
    }
}
