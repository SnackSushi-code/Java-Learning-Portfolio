/*********************************************************
* Filename: EmployeeDatabaseNF.java
* Author: Nicholas Fernandez
* Created: 2/20/2026
* Modified: 2/22/2026
* Purpose:  Class to manage a database of employees, allowing for adding, finding, and removing employees
* Attributes:  employees (ArrayList of EmployeeNF objects)
*
* Methods:  addEmployee(EmployeeNF emp), findEmployee(int ID), removeEmployee(int ID), getAllEmployees()
*********************************************************/
import java.util.ArrayList;
public class EmployeeDatabaseNF {
    private ArrayList<EmployeeNF> employees;

    public EmployeeDatabaseNF() 
    {
        employees = new ArrayList<>();
    }

    public boolean addEmployee(EmployeeNF emp) {
        if (findEmployee(emp.getID()) != null) {
            return false;
        }
        employees.add(emp);
        return true;
    }
    public EmployeeNF findEmployee(int ID) {
        for (EmployeeNF e : employees) {
            if (e.getID() == ID) {
                return e;
            }
        }
        return null;
    }

    public EmployeeNF removeEmployee(int ID) {
        EmployeeNF emp = findEmployee(ID);
        if (emp != null) {
            employees.remove(emp);
        }
        return emp;
    }

    public ArrayList<EmployeeNF> getAllEmployees() {
        return employees;
    }
}
