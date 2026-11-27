/*
Question: Write a Java program to demonstrate single inheritance using Employee and Manager classes.

The program should:
1. Create a parent class named Employee with data members name and salary.
2. Define a method displayDetails() in the Employee class to display the employee's name and salary.
3. Create a child class named Manager that inherits from the Employee class.
4. Add a data member department in the Manager class.
5. Create an object of the Manager class in the main() method.
6. Access the inherited displayDetails() method and the department variable using the Manager class object.

Demonstrate how a child class can access the properties and methods of its parent class through inheritance.
*/
package Unit_4;

public class Employee {
String name = "Rupesh";
double salary = 30000;

void displayDetails(){
    System.out.println(name + " " + salary);
}
}
class Managers extends Employee{
    String department = "IT";

    public static void main(String[] args){

        Managers m1 = new Managers();
        m1.displayDetails();
        System.out.println(m1.department);
    }
}
