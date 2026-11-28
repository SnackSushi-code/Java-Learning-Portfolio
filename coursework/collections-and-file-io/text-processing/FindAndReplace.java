import java.util.Scanner; 
public class FindAndReplace 
{
    public static void main(String[] args) 
    {
        FindAndReplace app =  new FindAndReplace();
        app.runApp();
    }

    public void runApp()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence or just press enter: ");
        String sentence   =  sc.nextLine();

        while(!sentence.isBlank())
        {
            sentence = cleanUpSentence(sentence);
            System.out.print("Enter a word to replace: ");
            String origWord = sc.nextLine();
            System.out.print("Enter a replacement word: ");
            String replacementWord = sc.nextLine();
            String resultSent = replaceWord(sentence, origWord, replacementWord);
            System.out.println(resultSent);
           
            System.out.print("Enter a character to replace: ");
            char origChar = sc.nextLine().charAt(0);
            System.out.print("Enter a replacement character: ");
            char replacementChar = sc.nextLine().charAt(0);
            resultSent = replaceCharacter(sentence, origChar, replacementChar);
            System.out.println(resultSent);

            System.out.print("Enter a sentence or just press enter: ");
            sentence = sc.nextLine(); 

        }
        sc.close();
        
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
        else if(character >= 'A' && character <= 'Z')
        {
            cleanSent += character;
        }
        else if(character >= '0' && character <= '9')
        {
            cleanSent += character;
        }
        else if(character == ' ')
        {
            cleanSent += character;
        }
    }
     return cleanSent;
    }
    
    public String  replaceWord(String sentence, String originalWord, String replacement)
    {
        String changedSentence = "";

    while(!sentence.isEmpty())
    {
        String wordStr = "";
        int posOfSpace = sentence.indexOf(" ");

        if(posOfSpace == -1) 
        {
            wordStr = sentence;
            sentence = "";
        }
        else
        {
            wordStr = sentence.substring(0, posOfSpace);
            sentence = sentence.substring(posOfSpace + 1);
        }

        if(wordStr.equals(originalWord))
        {
            changedSentence += replacement;
        }
        else
        {
            changedSentence += wordStr;
        }

        if(!sentence.isEmpty())
        {
            changedSentence += " ";
        }
    }

    return changedSentence;
    }

    public String replaceCharacter(String sentence, char origChar, char replacementChar)
    {
        String changedSentence = "";
       for(int i = 0; i < sentence.length(); i++)
       {
        
       }
         return changedSentence;
    }
}
