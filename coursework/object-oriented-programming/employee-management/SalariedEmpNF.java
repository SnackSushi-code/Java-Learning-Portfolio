/*********************************************************
* Filename: SalariedEmpNF.java
* Author: Nicholas Fernandez
* Created: 2/20/2026
* Modified: 2/22/2026
* Purpose:  Represents a salaried employee in the system
* Attributes: annualSalary
*
* Methods:  calculatePay(), toString()
***********************************************************/
public class SalariedEmpNF extends EmployeeNF {
    private double annualSalary;

    public SalariedEmpNF(int ID, String FirstName, String LastName, double annualSalary) 
    {
        super(ID, FirstName, LastName);
        this.annualSalary = annualSalary;
    }

    public double getAnnualSalary() 
    {
        return annualSalary;
    }

    public void setAnnualSalary(double annualSalary) 
    {
        if (annualSalary >= 0) 
        {
            this.annualSalary = annualSalary;
        }
    }

    
     public void calculatePay() 
     {
      setPay(annualSalary / 52.0);
     }
       public String toString() 
        {
        return super.toString() + "\nType: Salaried" + "\nAnnual salary: " + String.format("%.2f", annualSalary);
        }
}