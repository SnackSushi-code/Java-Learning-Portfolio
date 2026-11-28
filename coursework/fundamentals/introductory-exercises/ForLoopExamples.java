public class ForLoopExamples{
    public static void main(String[] args) {
        //for loop that will add all integers between num1 and num2 inclusive of end points.
        int num1 = 1;
        int num2 = 5;
        int total = 0;
        for (int i = num1; i <= num2; i++){
            total = total + i;
        } 
        System.out.println("The sum from " + num1 + " to " + num2 + " = "
            + total);

        //for loop that will display and add up all the divisors of a given integer other than itself
        //Reusing some of the prior variables.
        total = 1; //started at 1 because 1 divides everything
        num1 = 661;

        System.out.println("1 is a divisor of " + num1);
        for(int divisor = 2; divisor < num1; divisor++)
        {
            if(num1 % divisor == 0)
            {
                System.out.println(divisor + " is a divisor of " + num1);
                total = total + divisor;
            }
        }
        System.out.println("The sum of all of the divisors less than the number is " + total);

    }//end main
}//end class