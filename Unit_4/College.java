/*
Question: Write a Java program to demonstrate the use of the super keyword in method overriding.

The program should:
1. Create a parent class named College with a data member name initialized with "BCA Nepal".
2. Define a method display() in the College class to display the college name.
3. Create a child class named Founder that inherits from the College class.
4. Override the display() method in the Founder class.
5. Use the super keyword to call the parent class's display() method from the child class.
6. Display the founder's name ("Rupesh Adhikari") after displaying the college name.
7. Create an object of the Founder class in the main() method and call the display() method.
*/
package Unit_4;

public class College {
    String name = "BCA Nepal";

    void display()
    {
        System.out.println(name);
    }
}
class Founder extends College {
    
    void display()
    {
        super.display();
        System.out.println("Rupesh Adhikari");
    }
}
class Test {
    public static void main(String[] args) {
        Founder f1 = new Founder();
        f1.display();
    }
}
