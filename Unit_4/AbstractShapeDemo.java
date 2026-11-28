package Unit_4;

// Q. Write a Java program to demonstrate an abstract class.

abstract class ShapeAbstractDemo {

    abstract void calculateArea();

    void display() {
        System.out.println("Calculating Area of Shape");
    }
}

class CircleAbstractDemo extends ShapeAbstractDemo {

    @Override
    void calculateArea() {
        double radius = 7.0;
        double area = radius * radius * 3.14;

        display();
        System.out.println("Area of a Circle is " + area);
    }
}

class RectangleAbstractDemo extends ShapeAbstractDemo {

    @Override
    void calculateArea() {
        int length = 9;
        int breadth = 6;
        double area = length * breadth;

        display();
        System.out.println("Area of a Rectangle is " + area);
    }
}

public class AbstractShapeDemo {

    public static void main(String[] args) {

        ShapeAbstractDemo obj1 = new CircleAbstractDemo();
        obj1.calculateArea();

        System.out.println();

        ShapeAbstractDemo obj2 = new RectangleAbstractDemo();
        obj2.calculateArea();
    }
}