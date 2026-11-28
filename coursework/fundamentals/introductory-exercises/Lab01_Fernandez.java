//Filename Lab01_Fernandez 

public class Lab01_Fernandez {

  
    public static void main(String[] args){
        //PR1 Define 4 integers
        int numA = 5;
        int numB = 2;
        int numC = 17;
        int numD = 20;

        //PR2 Define 4 Strings
        String strA = "Hello";
        String strB = "There";
        String strC = "World";
        String strD = "!";

        //PR3 Define 2 Boolean variables 
        boolean boolA = true;
        boolean boolB = false;
        
        //PR 4 Define and assign boolean variables using relational operators and condtional expressions
        boolean boolC = numA > numC;
        boolean boolD = numC >= numB;

        //PR 5 define 2 double variables
        double dubA = 5.8;
        double dubB =-2.9;

       //PR 6  Compare the two double variables and print a message
        if (dubA > dubB){
            System.out.println("dubA is larger than dubB.");
         } else if (dubB > dubA){
            System.out.println("dubB is larger than dubA");
         }else {
            System.out.println("dubA == dubB");
         }

         //PR 7 Write a  for loop and display integers from 10 to 100 in increments of 10 
         for(int i = 10; i <= 100; i += 10) {
            System.out.println(i);
         }
         
         //PR 8 write a while loop that displays integers from 10 to 100 in increments of 10
         int n = 10;
         while (n <= 100){
            System.out.println(n);
            n += 10;
         }

         //PR 9 Define 2 integers and use at least 3 arithmetic expressions (+ - * / %)

         int j = 20;
         int f = 2;
        
         int Jeff = f * j;
         System.out.println(Jeff);
         int D = j - f;
         System.out.println(D);
         int Jimmy = f % j;
         System.out.println(Jimmy);

         //PR 10 Write a for loop that computes and prints the sum of all odd numbers between 1 and 10
        for (int g = 1; g <= 99; g += 2) {
            System.out.println(g);

        //PR 11 Write a do-while loop that prints numbers 1 through 10 in reverse order
        int k = 10;
        do {
            System.out.println(k);
            k--;
        } while (k > 0);
    

         //FR1 Display numbers starting from 0 to a pre-defined integer
        
    int cal = 0;
    do { 
        System.out.println(cal);
        cal++;
    } while (cal <= 20);

    
    //FR2 Display values of predefined positive integer in multiples of 2 until value is greater than 100
    int shark = 1;
    while (shark <= 100) {
    System.out.println(shark);
    shark *= 2;
    }
   
    //FR3 Display the sum of 5 integer values using one variable inside a loop
    int dave = 9;
    for (int i = 1; i <= 5; i++){
        dave += i; 
    }
    System.out.println(dave);


    //FR4 Determine and display conditions and message from pdf Lab01
if (dave <= 0){
    System.out.println("Value is less than or equal to 0");
}
if ((dave > 50)&&(dave < 100)){
        System.out.println("Value is between 50 and 100");
    } 
if (dave >= 100){
        System.out.println("Value is greater than or equal to 100");
} 
if ((dave % 2)==0){
    System.out.println("Value is even");
} 
if ((dave % 2)!=0){
    System.out.println("Valuse is odd");
}


//FR 5 Use predefined integer and compute the sum from 1 to int using a loop, then print total
for ( shark = 1;shark<=j; shark++){
    System.out.println(shark);
}








 
//FR 6 use predefined int  num and display the first 10 multiples as (9 x 3 = 27)

int Jerry = f * 1;
System.out.println( f+" x 1 = " +Jerry);
int Jeffery = f * 2;
System.out.println(f+" x 2 = " +Jeffery);
int Word = f * 3; 
System.out.println(f+" x 3 = " +Word);
int Ur= f*4;
System.out.println(f+" x 4 = " +Ur);
int Yum = f*5;
System.out.println(f+" x 5 = "+Yum);
int YUM = f*6;
System.out.println(f+" x 6 = "+YUM);
int YUMYUM = f*7;
System.out.println(f+" x 7 = "+YUMYUM);
int Yummy = f*8;
System.out.println(f+" x 8 = "+Yummy);
int Yummers=f*9;
System.out.println(f+" x 9 = "+Yummers);
int YUMMERS=f*10;
System.out.println(f+" x 10 = "+YUMMERS);








//FR7 Print message using a loop 5 times
for (int i =1; i <= 5; i++){
System.out.println("Hello There World!");
}


break; 

}

}
}

