package in.kce.main;

import java.util.Scanner;

import in.kce.service.EmployeeService;

public class TestEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Employee Management System =====");
        System.out.println("1. Store Employee");
        System.out.println("2. Update Employee");
        System.out.println("3. Fetch One Employee");
        System.out.println("4. Fetch All Employees");
        System.out.println("5. Delete Employee");
        System.out.print("Enter your choice: ");

        int option = sc.nextInt();

        EmployeeService employeeService = new EmployeeService();

        switch (option) {

        case 1:

            System.out.print("Enter Employee ID: ");
            int empId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Employee Name: ");
            String empName = sc.nextLine();

            System.out.print("Enter Designation: ");
            String designation = sc.nextLine();

            boolean result = employeeService.saveEmployee(empId, empName, designation);

            if (result) {
                System.out.println("Employee Stored Successfully");
            } else {
                System.out.println("Employee Not Stored");
            }
            break;

        case 2:
            System.out.println("Update Employee");
            break;

        case 3:
            System.out.println("Fetch One Employee");
            break;

        case 4:
            System.out.println("Fetch All Employees");
            break;

        case 5:
            System.out.println("Delete Employee");
            break;

        default:
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}