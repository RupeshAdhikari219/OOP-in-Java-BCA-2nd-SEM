/*
    Create a parent class Employee with the attributes 
    Ename, Address, age, and email, and a display() method. 
    Create a child class Manager, override the display() method, 
    and also call the parent class's display() method.
*/

package PracticeQuestions;

public class Employee {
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
class Manager extends Employee {
    @Override 
    void display()
    {
        super.display();
    }

    public static void main(String[] args) {
        Employee e = new Manager();
        e.Ename = "Rupesh Adhikari";
        e.Address = "Jhapa-5";
        e.age = 19;
        e.email = "rupesh@email.com";
        e.display(); 
    }
}