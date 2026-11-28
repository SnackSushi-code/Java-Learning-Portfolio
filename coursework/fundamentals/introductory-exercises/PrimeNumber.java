
import java.util.Scanner;
public class PrimeNumber
{
    public static void main(String[] args) {
        Scanner Jimmy = new Scanner(System.in);
        System.out.print("Enter an integer or just press enter: ");
        String numStr = Jimmy.nextLine();
    
    while(!numStr.isBlank())
{
    int num = Integer.parseInt(numStr);

    //Check to see if not prime immediately

    if (num <= 1)
{
    System.out.println(num + " is not prime");
}
    else { //time to do work
    if (num == 2)
{
    System.out.println(num + " is prime");
}
    else{
    int divisor;
    for(divisor = 2; divisor < num; divisor++)
{
    if(num % divisor == 0)
         {
            System.out.println(num + " is not prime");
            break;
        }
}
    if (divisor == num)
{
    System.out.println(num + " is prime.");
}
}
}
    System.out.print("Enter an integer or just press enter: ");
    numStr = Jimmy.nextLine();
}
Jimmy.close();

    }//end main
}//end class
