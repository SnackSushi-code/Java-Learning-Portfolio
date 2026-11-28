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



   public class REC {
    private double LENGTH;
    private double WIDTH;

    public  REC()
    {
        LENGTH = 0;
        WIDTH = 0;
    }
    public REC(double LENGTH,double WIDTH)
    {
        setLENGTH(LENGTH);
        setWIDTH(WIDTH);
    }
    public void setLENGTH (double LENGTH)
    {
        if (LENGTH < 0)
        {
            this.LENGTH = 0; 
        }
        else
        {
            this.LENGTH = LENGTH;
        }
    }

    public void setWIDTH (double WIDTH)
    {
        if(WIDTH < 0)
        {
            this.WIDTH = 0;
        }
        else
        {
            this.WIDTH = WIDTH;
        }
    }
    public double getLENGTH()
    {
        return LENGTH;
    }
    public double getWIDTH()
    {
        return WIDTH;
    }
    public double getAREA()
    {
        return LENGTH * WIDTH;
    }
    public double getPERIM()
    {
    return 2 * (LENGTH + WIDTH);
    }
    public String getTYPE()
    {
        if ( LENGTH == WIDTH && LENGTH > 0)
        {
            return "Square";
        }
        return "Rectangle";
    }
}
