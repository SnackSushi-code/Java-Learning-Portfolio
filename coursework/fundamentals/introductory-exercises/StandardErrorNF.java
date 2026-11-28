/*
    Follow all instructions that are in comments.
    Do NOT remove the comments. Work around them.
    1) Change the name of the file and the class so
    that it has your initials at the end.
    2) Put your name and date as comments just below
    this comment block.
    3) Go to the methods below and follow the 
    comments to fill in missing code.
 */
//Nicholas Fernandez 
//1/26/2026
import java.util.Scanner;

public class StandardErrorNF {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Do you want to calculate the standard error of the mean? (Y/N) ");
        String answer = scan.nextLine();
        while (answer.equalsIgnoreCase("y")) {
            /*Call the getSampleSize method by passing the Scanner variable and assigning its return value to a variable defined as size.
             */
             double SIZE = getSampleSize(scan);

 /*
                 Call the doCalculations method and pass it the size variable.
             */
            //
            doCalculations(SIZE);
            System.out.print("Do you want to calculate the standard error of the mean? (Y/N) ");
            answer = scan.nextLine();
        }
        scan.close();
    }//end main

    public static double getSampleSize(Scanner scan) {

        /*
            Write statements that will get the value for the population size from the user.
            The size is a double value but you will need to get a string and then convert the string.
            Keep asking the user for a size as long as the user gives you zero or a negative value.
            Once you get a good size, return it.
         */
        double SIZE = 0; 
        while(SIZE <= 0)
        {
            System.out.println("Please Enter the Population Size");
            String input = scan.nextLine();
            SIZE = Double.parseDouble(input);
            if (SIZE <= 0)
            {
                System.out.println("Size must be positive. Please try again");
            }

        }
return SIZE;
   
   
        }


    public static void doCalculations(double size) {
        /*
            Calculate and display the standard error of the mean as defined in the accompanying PDF document.
            Use printf to display double values with 2 decimal places and integers without decimals. If you don't know how to use printf, just use println.
            Note that sigma (standard deviation) is 12.
         */

System.out.println("The standard error of the mean for a popilation size of %.2f\n"); 


    }
}//end class
