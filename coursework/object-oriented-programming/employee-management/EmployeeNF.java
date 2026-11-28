/*********************************************************
* Filename: EmployeeNF.java
* Author: Nicholas Fernandez
* Created:  2/20/2026
* Modified:2/22/2026
* Purpose:  Abstract class for employee information and pay calculation
* Attributes: ID, FirstName, LastName, Pay
*
* Methods:  calculatePay(), toString() 
*********************************************************/
public abstract class EmployeeNF {
    private int ID;
    private String First;
    private String Last;
    private double Pay;

    public EmployeeNF(int ID, String FirstName, String LastName) 
    {
        this.ID = ID;
        this.First = FirstName;
        this.Last = LastName;
        this.Pay = 0;
    }

    public int getID() {
        return ID;
    }
    public String getFirstName() 
    {
        return First;
    }
    public String getLastName() 
    {
        return Last;
    }
    public double getPay() 
    {
        return Pay;
    }
    public void setPay(double Pay) 
    {
       if (Pay >= 0) 
       {
            this.Pay = Pay;
       }
    } 
    public abstract void calculatePay();
    public String toString() 
    {
       return "Employee ID: " + ID + "\nFull name: " + First + " " + Last;
    }

}