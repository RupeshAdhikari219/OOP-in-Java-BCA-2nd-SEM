// Java program to demonstrate the use of parameterized constructor
package Assignment.Unit3;

public class Employee1 {
  
    String name;
    int id;
    double salary;

    // Parameterized Constructor
    Employee1(String name, int id, double salary) {

        this.name= name;
        this.id= id;
        this.salary= salary;
    }

    // Method to display employee details
    void display() {
        System.out.println("Employee Name: " + name );
        System.out.println("Employee ID: " + id );
        System.out.println("Employee Salary: " + salary );
        System.out.println();
    }
    public static void main(String[] args) {
        // Creating two Employees objects
        Employee1 e1=new Employee1("Rupesh Adhikari", 219, 280000);
        Employee1 e2=new Employee1("BCA Nepal", 220, 2500000);

        // Displaying employee details
        e1.display();
        e2.display();
    }
}
