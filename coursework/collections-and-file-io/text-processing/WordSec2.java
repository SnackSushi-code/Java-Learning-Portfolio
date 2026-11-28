public class WordSec2 {
    //(dont use protect)
    private String word;
    private int wordCount;
    private boolean validWord;


    public WordSec2(String wordStr)
    {
       validWord = true;
       if(wordStr == null || wordStr.isEmpty())
       {
            wordStr = "";
           validWord = false;
       }
       word = wordStr;
       wordCount = 0;
       if(validWord)
       {
           wordCount = 1;
       }
    }

    public String getWord(){return word;}
    public int getWordCount(){return wordCount;}
    public boolean isValidWord(){return validWord;}
    public void incrementCount()
    {
        if(validWord)
        {
            wordCount++;
        }
    }


}