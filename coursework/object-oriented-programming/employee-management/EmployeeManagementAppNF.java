/*********************************************************
* Filename: EmployeeManagementAppNF.java
* Author: Nicholas Fernandez
* Created: 2/20/2026
* Modified: 2/22/2026
* Purpose:  Main application class for managing employee data, including adding, editing, finding, and removing employees, as well as saving and loading employee data from a file.
* Attributes:  
*
* Methods:  runApp(), displayMenu(), addEmployee(), editEmployee(), findEmployee(), removeEmployee(), displayAll(), displayEmployee(), loadDatabase(), saveDatabase()
*********************************************************/

import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

public class EmployeeManagementAppNF {
    public static void main(String[] args) {
        EmployeeManagementAppNF app = new EmployeeManagementAppNF();
        app.runApp();
    }

    public void runApp() 
    {
        Scanner manage = new Scanner(System.in);
        EmployeeDatabaseNF database = new EmployeeDatabaseNF();

        loadDatabase(database);
        boolean running = true;

        while (running)
        {
            displayMenu();
            String choice = manage.nextLine();

            if (choice.equals("1")) addEmployee(manage, database);
            else if (choice.equals("2")) editEmployee(manage, database);
            else if (choice.equals("3")) findEmployee(manage, database);
            else if (choice.equals("4")) removeEmployee(manage, database);
            else if (choice.equals("5")) displayAll(database);
            else if (choice.equals("6")) saveDatabase(database);
            else if (choice.equals("99")) 
            {
                System.out.println("Goodbye.");
                running = false;
            }
        }
        manage.close();
    }
    private void displayMenu() {
        System.out.println("1) Add employee");
        System.out.println("2) Edit employee data");
        System.out.println("3) Find employee");
        System.out.println("4) Remove employee");
        System.out.println("5) Display data on employees");
        System.out.println("6) Save employee data");
        System.out.println("99) Exit");
        System.out.print("Enter choice: ");
    }
    private void addEmployee(Scanner manage, EmployeeDatabaseNF database) {

        System.out.print("Add employee - choose type (H or S): ");
        String type = manage.nextLine();

        if (!type.equals("H") && !type.equals("S")) {
            System.out.println("Invalid employee category.");
            return;
        }

        System.out.print("Enter employee ID: ");
        int id = Integer.parseInt(manage.nextLine());

        System.out.print("Enter first name: ");
        String first = manage.nextLine();

        System.out.print("Enter last name: ");
        String last = manage.nextLine();

        EmployeeNF emp;

        if (type.equals("H")) {
            System.out.print("Enter hours worked: ");
            double hours =
                    Double.parseDouble(manage.nextLine());

            System.out.print("Enter pay rate: ");
            double rate =
                    Double.parseDouble(manage.nextLine());

            emp = new HourlyEmpNF(id, first, last, hours, rate);
        } else {
            System.out.print("Enter annual salary: ");
            double salary =
                    Double.parseDouble(manage.nextLine());

            emp = new SalariedEmpNF(id, first, last,salary);
        }

        if (database.addEmployee(emp)) {
            System.out.println("Employee added successfully.");
        } else {
            System.out.println("Duplicate employee ID.");
        }
    }


    private void editEmployee(Scanner manage,EmployeeDatabaseNF database) {

        System.out.print("Enter employee ID to edit: ");
        int id = Integer.parseInt(manage.nextLine());

        EmployeeNF emp = database.findEmployee(id);

        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        if (emp instanceof HourlyEmpNF) {
            HourlyEmpNF h = (HourlyEmpNF) emp;

            System.out.print("Enter new hours worked: ");
            h.setHoursWorked(
                    Double.parseDouble(manage.nextLine()));

            System.out.print("Enter new pay rate: ");
            h.setHourlyRate(
                    Double.parseDouble(manage.nextLine()));
        } else {
            SalariedEmpNF s = (SalariedEmpNF) emp;

            System.out.print("Enter new annual salary: ");
            s.setAnnualSalary(
                    Double.parseDouble(manage.nextLine()));
        }

        System.out.println("Employee updated successfully.");
    }

    private void findEmployee(Scanner manage,
                              EmployeeDatabaseNF db) {

        System.out.print("Enter employee ID to find: ");
        int id = Integer.parseInt(manage.nextLine());

        EmployeeNF emp = db.findEmployee(id);

        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        displayEmployee(emp);
    }

     private void removeEmployee(Scanner manage, EmployeeDatabaseNF database) {

        System.out.print("Enter employee ID to remove: ");
        int ID = Integer.parseInt(manage.nextLine());
        EmployeeNF emp = database.removeEmployee(ID);

        if (emp == null) 
        {
            System.out.println("Employee not found.");
            return;
        }
        emp.calculatePay();
        System.out.println("Employee removed.");
        displayEmployee(emp);
    }
     
    
        private void displayAll(EmployeeDatabaseNF database) 
    {

        for (EmployeeNF e : database.getAllEmployees()) 
        {
            displayEmployee(e);
            System.out.println("*".repeat(12));
        }
    }
    private void displayEmployee(EmployeeNF emp) 
    {
        emp.calculatePay();
        System.out.println(emp.toString());
        System.out.println("Pay: " + String.format("%.2f", emp.getPay()));
    }
    private void loadDatabase(EmployeeDatabaseNF database) {

        try {
            Scanner file =
                new Scanner(new File("employeeDatabase.txt"));

            while (file.hasNextLine()) {
                String[] parts =
                        file.nextLine().split(" ");

                if (parts[0].equals("H")
                        && parts.length == 6) {

                    database.addEmployee(new HourlyEmpNF(
                            Integer.parseInt(parts[1]),
                            parts[2], parts[3],
                            Double.parseDouble(parts[4]),
                            Double.parseDouble(parts[5])));
                }

                if (parts[0].equals("S")
                        && parts.length == 5) {

                    database.addEmployee(new SalariedEmpNF(
                            Integer.parseInt(parts[1]),
                            parts[2], parts[3],
                            Double.parseDouble(parts[4])));
                }
            }
            file.close();
        } catch (Exception e) {
            System.out.println("File not found.");
        }
    }
    private void saveDatabase(EmployeeDatabaseNF database) {

        try {
            PrintWriter out =
                    new PrintWriter("employeeDatabase.txt");

            for (EmployeeNF e : database.getAllEmployees()) {

                if (e instanceof HourlyEmpNF) {
                    HourlyEmpNF h = (HourlyEmpNF) e;
                    out.println("H " + h.getID() + " "
                            + h.getFirstName() + " "
                            + h.getLastName() + " "
                            + h.getHoursWorked() + " "
                            + h.getHourlyRate());
                } else {
                    SalariedEmpNF s = (SalariedEmpNF) e;
                    out.println("S " + s.getID() + " "
                            + s.getFirstName() + " "
                            + s.getLastName() + " "
                            + s.getAnnualSalary());
                }
            }

            out.close();
            System.out.println("Employee data saved.");
        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }
}