/*
Question: Write a Java program to demonstrate the use of the super keyword to access parent class variables.

The program should:
1. Create a parent class named University with a data member name initialized with "This is a University".
2. Define a method showDetails() in the University class to display the name.
3. Create a child class named Child that inherits from the University class.
4. Declare another data member name in the Child class initialized with "This is a College".
5. Override the showDetails() method in the Child class.
6. Display the child class variable using name and the parent class variable using super.name.
7. Create an object of the Child class in the main() method and call the showDetails() method.

Demonstrate how the super keyword is used to access a parent class variable when both parent and child classes have variables with the same name.
*/
package Unit_4;

public class University {
    String name = "This is a University";

    void showDetails()
    {
        System.out.println(name);
    }
}
class Child extends University{
    String name = "This is a College";

    void showDetails()
    {
        System.out.println(name);
        System.out.println(super.name);
    }
}
class Tests{
    public static void main(String[] args) {
        Child c1 = new Child();
        c1.showDetails();
    }
}
