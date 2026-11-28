/********************************************************
* Filename: Lab05_Rectangle_Fernandez.java
* Author: Nicholas Fernandez
* Created: 2/10/2026
* Modified: 
* Purpose: Provide the rectangle class for the Shapes app. 
* Attributes: length, width
* Methods: public , class, extends, Lab05_Shape_Fernandez, double, getLength, getWidth, calcArea, calcPerimeter, length,width 
*********************************************************/

public class Lab05_Rectangle_Fernandez extends Lab05_Shape_Fernandez {
    
    private double length;
    private double width;

    public Lab05_Rectangle_Fernandez(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    @Override
    public double calcArea() {
        return length * width;
    }

    @Override
    public double calcPerimeter() {
        return 2 * (length + width);
    }
    
}
