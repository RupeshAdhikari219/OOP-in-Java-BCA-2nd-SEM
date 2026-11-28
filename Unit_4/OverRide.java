/*
Question: Write a Java program to demonstrate method overriding and the use of the super keyword.

The program should:
1. Create a parent class named Employee with data members Ename, Address, age, and email.
2. Define a method display() in the Employee class to display the employee's details.
3. Create a child class named Manager that inherits from the Employee class.
4. Override the display() method in the Manager class.
5. Use the super keyword to call the parent class's display() method from the overridden method.
6. Create a parent class reference to refer to the Manager class object.
7. Initialize the employee details using the parent class reference and display them by calling the display() method.

Demonstrate method overriding and how the super keyword is used to access the parent class method.
*/
package Unit_4;

public class OverRide {
    String Ename;
    String Address;
    int age;
    String email;
    
    void display()
    {
        System.out.println("Name: "+ " " +Ename);
        System.out.println("Address: "+ " " + Address);
        System.out.println("Age: "+ " " + age);
        System.out.println("email: "+ " " + email);
    }
}
class Managers extends OverRide {
    @Override 
    void display()
    {
        super.display();
    }
}
class OverRideMain {
    public static void main(String[] args) {
        OverRide e = new Managers();
        e.Ename = "Rupesh Adhikari";
        e.Address = "Jhapa-5";
        e.age = 19;
        e.email = "rupesh@email.com";
        e.display(); 
    }
}