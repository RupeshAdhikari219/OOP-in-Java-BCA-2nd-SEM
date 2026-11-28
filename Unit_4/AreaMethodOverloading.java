package Unit_4;

// Q. Write a Java program to demonstrate method overloading by calculating the area of a rectangle and a square.

public class AreaMethodOverloading {

    double calculateAreaOfRectangle(int length, int breadth) {
        double area = length * breadth;
        return area;
    }

    double calculateAreaOfSquare(int side) {
        double area = side * side;
        return area;
    }

    public static void main(String[] args) {

        AreaMethodOverloading obj = new AreaMethodOverloading();

        double rectangle = obj.calculateAreaOfRectangle(3, 4);
        double square = obj.calculateAreaOfSquare(5);

        System.out.println(rectangle);
        System.out.println(square);
    }
}