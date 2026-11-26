/*
 * Question: Write a Java program to demonstrate an abstract class.
 *
 * 1. Create an abstract class named Shape.
 * 2. Declare an abstract method calculateArea().
 * 3. Declare a normal method display() that prints
 *    "Calculating Area of Shape".
 * 4. Create two subclasses: Circle and Rectangle.
 * 5. Override calculateArea() in Circle to calculate
 *    the area of a circle using radius.
 * 6. Override calculateArea() in Rectangle to calculate
 *    the area using length and breadth.
 * 7. Create objects of both subclasses and call their methods.
 */
package Assignment.Unit4;

public abstract class Shape {
    abstract void calculateArea();

    void display()
    {
        System.out.println("Calculating Area of Shape");
    }
}
class Circle extends Shape {
    @Override 
    void calculateArea()
    {
        double radius = 7.0;
        double Area = radius * radius * 3.14;
        display();
        System.out.println("Area of a Circle is" + " " + Area);
    }
}
class Rectangle extends Shape {
    @Override 
    void calculateArea()
    {
        int length = 9;
        int breath = 6;
        double Area = length * breath;
        display();
        System.out.println("Area of a Rectangle is "+ " " + Area );
    }
}
class Main {
    public static void main(String[] args)
    {
        Shape c = new Circle();
        c.calculateArea();
        System.out.println();
        Shape r = new Rectangle();
        r.calculateArea();
    }
}