package Assignment;

public class Employee {
  
    String name;
    int id;
    double salary;

    // Parameterized Constructor
    Employee(String name, int id, double salary) {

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
        Employee e1=new Employee("Rupesh Adhikari", 219, 280000);
        Employee e2=new Employee("BCA Nepal", 220, 2500000);

        // Displaying employee details
        e1.display();
        e2.display();
    }
}
