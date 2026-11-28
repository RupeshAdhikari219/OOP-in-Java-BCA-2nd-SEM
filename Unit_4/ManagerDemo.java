package Unit_4;

// Q. Write a Java program to demonstrate method overriding and the use of the super keyword in inheritance.

class EmployeeDemo {

    void displayEmployee(String name, double salary) {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

public class ManagerDemo extends EmployeeDemo {

    @Override
    void displayEmployee(String name, double salary) {

        super.displayEmployee(name, salary);

        System.out.println("Manager Department: IT");
    }

    public static void main(String[] args) {

        EmployeeDemo obj = new ManagerDemo();

        obj.displayEmployee("Rupesh", 200000);
    }
}