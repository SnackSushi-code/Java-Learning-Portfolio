import java.util.Scanner;

public class ExamGradeSec2 {
    public static void main (String[] args){
        Scanner lildarkie = new Scanner(System.in);
        String[] students = new String[5];
        int[] scores = new int[5];
        char[] letterGrades = new char[5];
        int numStudents = getDataFromUser(lildarkie, students,scores);
        {
            System.out.println("No data entered");
            return;
        }
        determineLetterGrades(numStudents, scores, letterGrades);
        displayData(numStudents, students, scores, letterGrades);
        doStatistics(numStudents, students, scores);

        lildarkie.close();

    }//End Main

    public static int getDataFromUser(Scanner lildarkie, String[] students, int[] scores)
    {
        int count = 0;
        System.out.print("Enter a student's name or just press enter:");
        String name = lildarkie.nextLine();
        while(!name.isBlank()&& count < students.length)
        {
            System.out.print("Enter the Score:");
            String scoreStr = lildarkie.nextLine();
            int score = Integer.parseInt(scoreStr);
            students[count] = name;
            scores[count] = score;
            count++;
            if(count < students.length)
            {
                System.out.print("Enter a student's name or just press enter:");
            name = lildarkie.nextLine();
            }
            else{
                System.out.print("No more room for data");
            }
        }
        
        return count;
    }
    public static void displayData (int numStudents, String[] students, int[] scores, char [] letterGrades)
    {
        for (int i=0; i< numStudents; i++)
        {
            System.out.printf("%s %d\n",students[i], scores [i]);
            
        }
        public static void determineLetterGrades(int numStus, int[] scores, char[] letter)   
        {
            for (int i = 0; i < numStus; i++)
            {
                letter[i] = getLetterGrades(scores[i]);
            }
        }
    }
    public static char getGrade(int score)
    {
        char letter = '';
        
        if(score >= 90)
        {
            letter = 'A';
        }
        else if (score >= 80)
        {
            letter = 'B';
        }
        else if (score >= 70)
        {
            letter = 'C';
        }
        else if (score >= 60)
        {
            letter = 'D';
        }
        else
        {
            letter = 'F';
        }
        return letter;
    }
    public static void doStatistics(int numStus,String[] students, int[] scores )
    {
        if (numStus <= 0)
        {
           System.out.println("No data");
            return;
        }
        int totalScore = 0;

        for( int i = 0; i < numStus; i++)
        {
            totalScore += scores[i];
        }

        double avg = (double) totalScore / numStus;
        System.out.printf("Average score: %.1f\n",avg);


    }
}//End Class
