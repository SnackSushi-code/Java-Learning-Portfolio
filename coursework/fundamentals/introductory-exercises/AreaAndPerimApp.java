/*********************************************************
* Filename: AreaAndPerimApp
* Author: Nicholas Fernandez
* Created: 1/27/26
* Modified: 1/31/26
*
* Purpose: Ask to user how many rectangles they would like then store and display it 
*
* Attributes: 
* Methods: Class, main(String[] args), getLENGTH, getTYPE, Scanner, if, else statements, void
*********************************************************/

import java.util.Scanner;

public class AreaAndPerimApp {

    public static void main(String[] args) {

        Scanner Shapes = new Scanner(System.in);

        System.out.print("Please Enter the Number of Rectangles from 1-15: ");
        int Count = Shapes.nextInt();

        if (Count < 1 || Count > 15) {
            System.out.println("This was an Invalid number of Rectangles.");
            return;
        }

        REC[] rec = new REC[Count];

        for (int R = 0; R < Count; R++) {
            System.out.println("Please Enter the Length for the Rectangle " + (R + 1) + ": ");
            double LENGTH = Shapes.nextDouble();

            System.out.println("Please Enter the Width for the Rectangle " + (R + 1) + ": ");
            double WIDTH = Shapes.nextDouble();

            rec[R] = new REC(LENGTH, WIDTH);  
        }

        System.out.printf("\n%-12s %-10s %-10s %-10s %-12s %-10s\n",
                "Rectangle", "Length", "Width", "Area", "Perimeter", "Type");

        for (int B = 0; B < Count; B++) {
            REC R = rec[B];  

            System.out.printf("%-12d %-10.2f %-10.2f %-10.3f %-12.3f %-10s\n",
                    (B + 1),
                    R.getLENGTH(),
                    R.getWIDTH(),
                    R.getAREA(),
                    R.getPERIM(),
                    R.getTYPE());
        }

        Shapes.close();
    }
}