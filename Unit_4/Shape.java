/*
Question: Write a Java program to demonstrate method overriding and runtime polymorphism using Shape and Square classes.

The program should:
1. Create a parent class named Shape with a method draw() that displays a general message about the shape.
2. Create a child class named Square that inherits from the Shape class.
3. Override the draw() method in the Square class to display a message indicating that the shape is a square.
4. Create a parent class reference to refer to the Square class object.
5. Call the draw() method using the parent class reference.

Demonstrate method overriding and runtime polymorphism in Java.
*/
package Unit_4;

public class Shape {
    
    void draw()
    {
        System.out.println("I do not know the type of shape");
    }
}
class Square extends Shape{

    @Override 
    void draw()
    {
        System.out.println("It is a Square Shape");
    }
}
class DemoShape {
    public static void main(String[] args) {
        Shape r = new Square();
        r.draw();
    }
}