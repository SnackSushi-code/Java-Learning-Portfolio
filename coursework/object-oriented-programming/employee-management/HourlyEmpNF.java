/*********************************************************
* Filename: EmployeeNF.java
* Author: Nicholas Fernandez
* Created: 2/20/2026
* Modified: 2/22/2026
* Purpose:  Represents an hourly employee in the system
* Attributes: hoursWorked, hourlyRate
*
* Methods:  calculatePay(), toString()
*********************************************************/
public class HourlyEmpNF  extends EmployeeNF{

    private double hoursWorked;
    private double hourlyRate;

    public HourlyEmpNF(int ID, String FirstName, String LastName, double hoursWorked, double hourlyRate) 
    {
        super(ID, FirstName, LastName);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public double getHoursWorked() 
    {
        return hoursWorked;
    }
    public double getHourlyRate() 
    {
        return hourlyRate;
    }

    public void setHoursWorked(double hoursWorked) 
    {
        if (hoursWorked >= 0) 
        {
            this.hoursWorked = hoursWorked;
        }
    }

    
    public void setHourlyRate(double hourlyRate) 
    {
        if (hourlyRate >= 0) 
        {
            this.hourlyRate = hourlyRate;
        }
    }

    
     public void calculatePay() {
        double total;
        if (hoursWorked <= 40) {
            total = hoursWorked * hourlyRate;
        } else {
            total = (40 * hourlyRate) +
                    ((hoursWorked - 40) * hourlyRate * 1.5);
        }
        setPay(total);
    }

    public String toString() {
        return super.toString() + "\nType: Hourly" + "\nHours worked: " + hoursWorked + "\nPay rate: " + String.format("%.2f", hourlyRate);
    }
    
}
