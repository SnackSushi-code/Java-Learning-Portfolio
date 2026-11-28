/********************************************************
* Filename: Lab05_ShapesApp_Fernandez.java
* Author: Nicholas Fernandez
* Created: 2/10/2026
* Modified: 
* Purpose: Manage a collection of Shape objects stored in an ArrayList. 
* Attributes:
*
* Methods: Arrays 
*********************************************************/
import java.util.Scanner;

public class Lab05_ShapesApp_Fernandez {
    public static void main(String[] args) {
        Lab05_ShapesApp_Fernandez app = new Lab05_ShapesApp_Fernandez();
        app.runApp();

    }
     
    public void runApp()
    {
        Scanner Shapes = new Scanner (System.in);
        System.out.println("Welcome to Shapeeee! How many shapes would you like? (Please input a value from 0 - 10)  ");
        int numShapees = Shapes.nextInt();

        if (numShapees == 0)
        {
            System.out.println("You have selected no shapes. Thank you for using Shapeeee! ByeBye!");
            return;
        }

        if (numShapees < 0 || numShapees > 10)
        {
            System.out.println("Invalid input. Please enter a number between 0 and 10.");
            return;
        }


        Lab05_Shape_Fernandez[] shapee = new Lab05_Shape_Fernandez[numShapees];

        for (int i = 0; i < numShapees; i++) {
            shapee[i] = createShape(Shapes);
        }

        for (int i = 0; i < shapee.length; i++) {
            displayShapeInfo(shapee[i]);
        }
    }

    public double getUserInputDouble(Scanner Shapes, String prompt,double min, double max) {
      double value;
      while (true) {
          System.out.print(prompt);
          value = Shapes.nextDouble();
          if (value >= min && value <= max) {
              return value;
          } 
            
          System.out.println("Invalid input. Please enter a number between " + min + " and " + max + ".");
        }
    }
     
    public Lab05_Shape_Fernandez createShape(Scanner Shapes)
    {
        int choice;

        while(true)
        {
            System.out.println("What Shapeee Would You Like? ");
            System.out.println("(1) Circle");
            System.out.println("(2) Rectangle");
            System.out.println("(3) Square");
            choice = Shapes.nextInt();

            if (choice >= 1 && choice <= 3) {
                break;
            }

            System.out.println("Invalid choice. Please enter 1, 2, or 3.");
        }

        if (choice == 1)
        {
            double radius = getUserInputDouble(Shapes,
                    "Enter the radius for circle (1.0-20.0): ",
                    1.0, 20.0);
            return new Lab05_Circle_Fernandez(radius);

        }

        if (choice == 2) 
        {
            double side = getUserInputDouble(Shapes,
                    "Enter the side length for square (1.0-20.0): ",
                    1.0, 20.0);
            
            return new Lab05_Square_Fernandez(side);
        }


        double length = getUserInputDouble(Shapes,
                "Please Enter the length of the rectangle (1.0-20.0): ",
                1.0, 20.0);

        double width = getUserInputDouble(Shapes,
                "please Enter the width of the rectangle (1.0-20.0): ",
                1.0, 20.0);

        return new Lab05_Rectangle_Fernandez(length, width);
     }

     public void displayShapeInfo(Lab05_Shape_Fernandez shape) {
        System.out.println("---------------------------------");

        if (shape instanceof Lab05_Circle_Fernandez) {
            Lab05_Circle_Fernandez c = (Lab05_Circle_Fernandez) shape;
            System.out.println("Circle:");
            System.out.printf("Radius: %.2f\n", c.getRad());
            System.out.printf("Area: %.2f\n", c.calcArea());
            System.out.printf("Circumference: %.2f\n", c.calcPerimeter());
        }
        else if (shape instanceof Lab05_Square_Fernandez) {
            Lab05_Square_Fernandez s = (Lab05_Square_Fernandez) shape;
            System.out.println("Square:");
            System.out.printf("Side: %.2f\n", s.getLength());
            System.out.printf("Area: %.2f\n", s.calcArea());
            System.out.printf("Perimeter: %.2f\n", s.calcPerimeter());
        }
        else if (shape instanceof Lab05_Rectangle_Fernandez) {
            Lab05_Rectangle_Fernandez r = (Lab05_Rectangle_Fernandez) shape;
            System.out.println("Rectangle:");
            System.out.printf("Length: %.2f\n", r.getLength());
            System.out.printf("Width: %.2f\n", r.getWidth());
            System.out.printf("Area: %.2f\n", r.calcArea());
            System.out.printf("Perimeter: %.2f\n", r.calcPerimeter());
        }
    }

}
