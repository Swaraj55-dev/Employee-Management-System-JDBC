package com.controller;

import java.util.Scanner;

import com.model.Employee;
import com.service.EmployeeService;

public class EmployeeController {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {

            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Insert Employee");
            System.out.println("2. Update Employee Salary");
            System.out.println("3. Delete Employee");
            System.out.println("4. Fetch All Employees");
            System.out.println("5. Exit");
            System.out.print("Enter Your Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter Id:");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter Name:");
                    String name = sc.nextLine();

                    System.out.println("Enter Email:");
                    String email = sc.nextLine();

                    System.out.println("Enter Department:");
                    String department = sc.nextLine();

                    System.out.println("Enter Salary:");
                    double salary = sc.nextDouble();
                    sc.nextLine();

                    System.out.println("Enter Designation:");
                    String designation = sc.nextLine();

                    System.out.println("Enter City:");
                    String city = sc.nextLine();

                    System.out.println("Enter Phone:");
                    long phone = sc.nextLong();

                    System.out.println("Enter Age:");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter Joining Date:");
                    String joiningDate = sc.nextLine();

                    Employee e = new Employee(id, name, email, department,
                            salary, designation, city, phone, age, joiningDate);

                    service.insertEmployee(e);
                    break;

                case 2:
                    System.out.println("Enter Employee Id:");
                    int updateId = sc.nextInt();

                    System.out.println("Enter New Salary:");
                    double newSalary = sc.nextDouble();

                    service.updateEmployee(updateId, newSalary);
                    break;

                case 3:
                    System.out.println("Enter Employee Id to Delete:");
                    int deleteId = sc.nextInt();

                    service.deleteEmployee(deleteId);
                    break;

                case 4:
                    service.fetchAllEmployees();
                    break;

                case 5:
                    System.out.println("Exited...!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice. Try Again.");
            }
        }
    }
}
