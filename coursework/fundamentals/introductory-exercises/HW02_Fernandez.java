/*********************************************************
* Filename: HW02_Fernandez
* Author: Nicholas Fernandez
* Created: 1/22/26
* Modified:1/25/26
*
* Purpose: Ask user to input student exams and present an organized array with student name, score, and there average score with letter grades
*
* Attributes:
*
* Methods: List of methods. Scanner, nextLine(), nextDouble(), nextInt()
*********************************************************/
import java.util.Scanner;
public class HW02_Fernandez {
    
    public static void main (String[] args){
        Scanner Goku = new Scanner(System.in);
        //Begin the arrays
        String[] StudentNames = new String [20];
        double[][] StudentScores = new double [20][3];
        int NumbStus;
        while (true)
        {
            System.out.println("Please Enter the number of Students (From 1-20): ");
            NumbStus = Goku.nextInt();
            Goku.nextLine();
// incase the user decides to input an value that is out of rang it will prompt Invalid number and have the user input another value till the value in the range
            if (NumbStus >= 1 && NumbStus <= 20)
            {
                break;
            }
            else
            {
                System.out.println("Invalid number of Students Pleas intput a number from 1 - 20 ");
            }        
        }
        
        for (int  Vegeta = 0; Vegeta < NumbStus; Vegeta++)
        {
            System.out.println("Please Enter a name for Student " +(Vegeta + 1 ) + ": ");
            StudentNames[Vegeta] = Goku.nextLine();
        for (int Kakarot = 0; Kakarot < 3; Kakarot++)
        {
            System.out.println("Please Enter Exam " + (Kakarot + 1 ) + " for " + StudentNames[Vegeta] + ": ");
            StudentScores [Vegeta][Kakarot] = Goku.nextDouble();
        }
        Goku.nextLine();
        }

        double[] AvgExamScores = new double[3];
        for (int Kakarot = 0; Kakarot < 3; Kakarot++)
        {
            double SharkySum = 0;
        for (int Vegeta = 0; Vegeta < NumbStus; Vegeta++)
        {
            SharkySum += StudentScores [Vegeta][Kakarot];
        }
        AvgExamScores[Kakarot] = SharkySum / NumbStus;
        }
        //this helps print the table headers with columns a little more organized
        System.out.printf("\n%-20s %8s %8s %8s %10s %8s\n", "Student Name", "Exam 1", "Exam 2", "Exam 3", "Average", "Grade" );
       
        for (int Vegeta = 0; Vegeta < NumbStus; Vegeta++)
        {
            double AVERAGE = (StudentScores [Vegeta][0] + StudentScores [Vegeta][1] + StudentScores [Vegeta][2]) / 3.0;

            char GRADE;
            if (AVERAGE >= 90.0)
            {
                GRADE ='A';
            }
            else if (AVERAGE >= 80.0)
            {
                GRADE = 'B';
            }
      
            else if (AVERAGE >= 70.0)
            {
                GRADE = 'C';
            } 
            else if (AVERAGE >= 60.0)
            {
                GRADE = 'D';
            }
            else
            {
            GRADE = 'F';
            }
            
            System.out.printf("%-20s %8.1f %8.1f %8.1f %10.1f %8c\n",
            StudentNames[Vegeta],
            StudentScores[Vegeta][0],
            StudentScores[Vegeta][1],
            StudentScores[Vegeta][2],
            AVERAGE,
            GRADE);


           
            System.out.printf("%-20s %8.1f %8.1f %8.1f\n",
            "Exam Averages",
            AvgExamScores[0],
            AvgExamScores[1],
            AvgExamScores[2]);

            Goku.close();




        }


    }
}
