package Unit_4;

// Q. Write a Java program to demonstrate method overriding and the use of the super keyword in inheritance.

class EmployeeSuper {
    void displayDetails(String name, double salary) {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

public class EmployeeSuperDemo extends EmployeeSuper {

    @Override
    void displayDetails(String name, double salary) {

        super.displayDetails(name, salary);

        System.out.println("Manager Department: IT");
    }

    public static void main(String[] args) {

        EmployeeSuper obj = new EmployeeSuperDemo();

        obj.displayDetails("Rupesh", 200000);
    }
}