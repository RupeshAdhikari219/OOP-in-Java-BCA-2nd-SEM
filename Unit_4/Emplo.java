/*
Question: Write a Java program to demonstrate method overriding and the use of the super keyword in inheritance.

The program should:
1. Create a parent class named Emplo with a method display() that accepts employee name and salary as parameters.
2. Display the employee's name and salary using the display() method.
3. Create a child class named Manager that inherits from the Emplo class.
4. Override the display() method in the Manager class.
5. Use the super keyword to call the parent class's display() method.
6. Display the manager's department (IT) in the overridden method.
7. Create a parent class reference to refer to the Manager class object and call the display() method to demonstrate runtime polymorphism.
*/
package Unit_4;

public class Emplo {
    void display(String name, double salary)
    {
        System.out.println("Name:"+ " " + name );
        System.out.println("Salary: "+ " " +salary);
    }
}
class Manager extends Emplo{
    @Override 
    void display(String name, double salary)
    {
        super.display(name,salary);

        System.out.println("Manager Departement : IT");
    }

    public static void main(String[] args)
    {
        Emplo e1 = new Manager();
        e1.display("Rupesh",200000);
    }
}