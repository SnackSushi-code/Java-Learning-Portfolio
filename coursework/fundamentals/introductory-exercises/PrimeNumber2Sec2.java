import java.util.Scanner;

public class PrimeNumber2Sec2
{

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String numStr = getInputFromUser(scan);
        while(!numStr.isBlank())
        {
            int num = Integer.parseInt(numStr);
            if(isPrime(num))
            {
                System.out.println(num + " is prime");
            }
            else{
                System.out.println(num + " is not prime.");
            }
            numStr = getInputFromUser(scan);
        }
        scan.close();
    }//end main

    public static String getInputFromUser(Scanner scanner)
    {
        System.out.print("Enter an integer or just press enter: ");
        String numStr = scanner.nextLine();
        return numStr;
    }

    public static boolean isPrime(int num)
    {
    //Check to see if not prime immediately
    if (num <= 1)
        {
            return false;
        }
        else { //time to do work
            if (num == 2)
            {
                return true;
            }
            else{
                
                int divisor;
                for(divisor = 2; divisor < num; divisor++)
                {
                    if(num % divisor == 0)
                    {
                        return false;
                    }
                }
                
                return true;

            }
        }
    }
}//end class


