/*
Question: Write a Java program to create a Vehicle class with data members: name, color, 
price, model, and year. Create an object, initialize its attributes, and display the vehicle details.
*/
package Unit_1;

public class StringDemo {
    public static void main(String[] args) {
        Vechile bmw = new Vechile();  //  This line creates a new Car object and assigns it to a variable named bmw
        bmw.name = "BMW";     //  String
        bmw.color = "WHITE";  //  String
        bmw.price = 1000000;  //  int → double (auto-widening)
        bmw.model = "X6";     //  String
        bmw.year = 2026;      //  int

        System.out.println("Vechile Name: " + bmw.name);
        System.out.println("Vechile Color: " + bmw.color);
        System.out.println("Vechile Price: " + bmw.price);
        System.out.println("Vechile Model: " + bmw.model);
        System.out.println("Vechile Year: " + bmw.year);
    }
}

class Vechile {  //  non-public class in same file
    String name;
    String color;
    double price;
    String model;
    int year;
}