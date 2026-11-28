/*********************************************************
* Filename: HW01_Fernandez
* Author: Nicholas Fernandez
* Created: 1/16/2026
* Modified:
* Purpose: Ask user for coefficients of a,b,c and analyze the quadratic equation
* Attributes:
*
* Methods: List of methods: static void main, equalsIgnoreCase (inputs read no matter capitilization, Math.sqtr (square root), nextDouble , %.1f\n (to make the numbers be shown in deciaml format)
*********************************************************/
//PR1 ^
import java.util.Scanner; 
public class HW01_Fernandez {
 public static void main(String[] args) {
 //PR2
     Scanner freckle = new Scanner(System.in);
 //PR3   
     double A; //Variable
     double B; //Variable 
     double C; //Variable
     double Jerry; //Discriminant
     double Rooty,Rootypie; //Names for the Roots

 //PR4 
    boolean Craig; //This is the name identifying as RealRootsExists Hope thats ok :)
 

//PR6
String Carl; //User Input Name
System.out.println("Do you want to analyze a quadratic equation? Yes (Y) or No (N):");
 Carl = freckle.nextLine();

 if (Carl.equalsIgnoreCase("N")){
    System.out.println("Thank you and have nice day! :) ");
    }
   //equalsIgnoreCase allows the user to type the input no matter the capitliztion 
while(Carl.equalsIgnoreCase("Y")){
   
    System.out.println("Please Enter a value for A: ");
    A = freckle.nextDouble();

if (A == 0){
    System.out.println("This is not a quadratic equation.");
}
else{
    
    System.out.print("Please Enter a value for B: ");
    B = freckle.nextDouble();

    System.out.print("Please Enter a value for C:");
    C = freckle.nextDouble();
//PR7
    Jerry = B * B - 4 * A * C; 
    Craig = (Jerry >= 0);

//PR5 
System.out.printf("Jerry: %.1f\n", Jerry);
if (!Craig){
    System.out.println("This quadratic equation has no real roots.");

}
else if (Jerry == 0) {
 Rooty = -B / (2 * A);
 System.out.printf("This quadratic equation has one root at: %.1f\n",Rooty);
}
else {// Ive decided to input Math.sqrt (square root)from the book to help with square roots
    Rooty = -B + Math.sqrt (Jerry) / (2 * A);
    Rootypie = -B - Math.sqrt(Jerry) / (2 * A);
    
    System.out.printf ("This quadratic equation has one root at: %.1f\n", Rooty);
    System.out.printf ("And another root at: %.1f\n",Rootypie);
 }
  System.out.println("Would you like to analyze another quadratic equation? Yes (Y) or No (N):");
    Carl = freckle.next();
 
    if (Carl.equalsIgnoreCase("N")){
    System.out.println("Thank you have a great day! :) ");
}    
}
}
}
}