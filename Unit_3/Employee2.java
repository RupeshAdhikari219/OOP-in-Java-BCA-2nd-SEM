/*
Question: Write a Java program to create an Employee class with data members name, employee ID, and salary.

The program should:
1. Use a parameterized constructor to initialize employee details.
2. Use the `this` keyword to assign values to instance variables.
3. Use the Scanner class to accept employee details from the user.
4. Create a method to display the employee details.
5. Create an object of the Employee class using the parameterized constructor and display the entered details.
*/
package Unit_3;

import java.util.Scanner;

public class Employee2 {

    String name;
    int id;
    double salary;

    // Parameterized Constructor
    Employee2(String name, int id, double salary) {

        this.name = name;
        this.id = id;
        this.salary = salary;

    }

    // Method to display employee details
    void display() {

        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Salary: " + salary);
        System.out.println();

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Employee Salary: ");
        double salary = sc.nextDouble();

        System.out.println();

        Employee2 e = new Employee2(name, id, salary);

        e.display();

        sc.close();
    }
}