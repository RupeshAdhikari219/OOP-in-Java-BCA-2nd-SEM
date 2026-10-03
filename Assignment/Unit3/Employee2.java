package Assignment.Unit3;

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