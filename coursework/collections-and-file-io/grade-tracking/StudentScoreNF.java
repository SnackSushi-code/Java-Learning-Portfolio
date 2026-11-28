/*********************************************************
* Filename: StudentScoreNF
* Author: Nicholas Fernandez
* Created: 1/20/2026
* Modified: 1/26/2026
* Purpose: Track student exams and their averages
* Attributes:
*
* Methods: List of methods: Arrays: 2D double array and 1D String array, Scanner, for/while loops, System.out.printf, and try and catch
*********************************************************/
import java.util.Scanner; 
public class StudentScoreNF{
    public static void main (String[] args)
    {
    //PR1 
        String [] courseCode = {"CS225", "CS101","MA201", "ENG102","PHY111"};
        Scanner BingBing = new Scanner(System.in);
        int [][] enrollment = new int [courseCode.length][3];
        
        
        while (true){
            System.out.printf("Please Enter Your Semester Code (0-2) or Press Q to Exit: ");
            String EricCartman = BingBing.nextLine();

            if (EricCartman.equals("q"))
            {
                break;
            }

            int BobbyGin = validateBobbyGin(EricCartman); 
            if (BobbyGin == -1)
            {
                System.out.println("Incorrect Value Please Enter a Valid Code" );
                continue; //allows to skip the code and proceed to the next iteration in a loop
            }    

                System.out.println("Please Enter the course code or Press Q to Exit: ");
                String BingBong = BingBing.nextLine();
                  
                int TomNJerry = FindCourse(courseCode,BingBong);
                
                if (TomNJerry == -1) {
                System.out.println("Invalid Course Code. Please try again");
                continue;
                }
                
                
                System.out.println("Please Enter the Number of Students or Press Q to Exit: ");
                String JimmyJohn = BingBing.nextLine();
                
                
                int stus; 
                // This helps to prevent the system form stopping if the user picks a wrong number 
                //the "try"block encloses what might cause an error in the code
                {
                try 
                {
                stus= Integer.parseInt(JimmyJohn);
                if (stus < 0)
                {
                    System.out.println("Invalid Number of Students. Please Try Again.");
                    continue;
                }    
                }
                //the "catch" block is executed if the exception (try block) occurs both help to manage errors or the system from stopping or crashing when a user inputs an invalid number
                catch (NumberFormatException e) 
                {
                    System.out.println("Invalid Number of Students. Please Try Again.");
                    continue;
                }

                enrollment [TomNJerry][BobbyGin] += stus;
            }
            System.out.println("Done Entering Values.");
            
            DisplayReport (courseCode, enrollment);
        }
        BingBing.close();
    }

// this  checks if the semester is 0 - 2

    public static int validateBobbyGin (String Jimmy)
    {
        try
        {
        int value = Integer.parseInt(Jimmy);
        if (value >= 0 && value <= 2)
        {
            return value;
        }
        }catch (NumberFormatException e)
        {
        }
    return -1;
    }
//This creates the array and their positions 

    public static int FindCourse (String[] Sharkies, String YumYum)
    {
        for (int i = 0; i < Sharkies.length; i++)
        {
            if (Sharkies[i].equalsIgnoreCase(YumYum))
            {
                return i;
            }
        }
    return -1;
    }
    public static double Average(int[][] Luna, int BobbyGin)
    {
        int John = 0;
        for (int i = 0; i < Luna.length; i++)
{
    John += Luna[i][BobbyGin];
}
return(double) John / Luna.length;
    }
    public static void DisplayReport (String[] Carl, int[][] Luna)
    {
        String[] SemNames = {"Fall","Spring","Summer"};
        for (int BobbyGin = 0; BobbyGin < 3; BobbyGin++)
        {
            System.out.println();
            System.out.println(SemNames[BobbyGin]+" Enrollments:");
            System.out.printf("%-10s %10s\n","Course","Students");
            for (int Sharkie = 0; Sharkie < Carl.length; Sharkie++){
                System.out.printf("%-10s %10d\n",
                Carl[Sharkie],
                Luna[Sharkie][BobbyGin]);
            }
            System.out.printf("Average Class Enrollment: %.1f\n", Average(Luna, BobbyGin));
        }

    }

}



    

