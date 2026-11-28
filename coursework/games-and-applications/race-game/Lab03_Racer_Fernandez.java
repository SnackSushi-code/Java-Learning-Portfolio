import java.util.Random;

/*********************************************************
* Filename: Lab03_Racer_Fernandez
* Author: Nicholas Fernandez
* Created: 1/27/2026
* Modified:1/29/26
* Purpose: Create a racing game that allows multiple racers to compete
* Attributes:
*
* Methods: List of methods:
*********************************************************/
public class Lab03_Racer_Fernandez {
    private String Formula1;
    private double Distance;

    public Lab03_Racer_Fernandez(String Formula1){
        this.Formula1 = Formula1;
        this. Distance = 0;
    }

    public void MoveRacer()
    {
        Random Rand = new Random();
        int Move = Rand.nextInt(11);
        Distance += Move;

    }

    public String GetName()
    {
        return Formula1;
    }
    public double GetDistance()
    {
        return Distance;
    }


    // toString tells how to print an object as text
    public String toString()
    {
        String out = "Name:"+ Formula1;
        out += "\nDistance:"+ Distance;
        return out;
    }


}
