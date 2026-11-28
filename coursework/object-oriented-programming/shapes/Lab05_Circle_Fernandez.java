/********************************************************
* Filename: Lab05_Circle_Fernandez.java
* Author: Nicholas Fernandez
* Created: 2/10/2026
* Modified: 
* Purpose: Provide the Circle class for the Shapes application. The Circle class is a subclass of the Shape class and includes attributes and methods specific to circles, such as radius, area, and circumference calculations.
* Attributes: radius (Rad) 
*
* Methods: extends, Rad, getRad, calcArea, calcPerimeter, double,public
*********************************************************/

public class Lab05_Circle_Fernandez extends Lab05_Shape_Fernandez {

    private double Rad; 

public Lab05_Circle_Fernandez(double radius) {
        this.Rad = radius;
    }

public double getRad() {
        return Rad;
    }

public double calcArea() {
        return Math.PI * Rad * Rad;
    }

public double calcPerimeter() {
        return 2 * Math.PI * Rad;
    }

  

}
