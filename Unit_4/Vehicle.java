/*
Question: Write a Java program to demonstrate single inheritance using a Vehicle class.

The program should:
1. Create a parent class named Vehicle with data members brand and speed.
2. Define a method displayVehicle() to display the vehicle's brand and speed.
3. Create a child class named Car that inherits from the Vehicle class.
4. Add data members model and price in the Car class.
5. Define a method displayCar() to display the car's model and price.
6. Create an object of the Car class in the main() method.
7. Access both parent class and child class methods using the child class object.

Demonstrate how a child class inherits the properties and methods of a parent class.
*/
package Unit_4;

public class Vehicle {
    String brand = "Toyota";
    int speed = 120;

    void displayVehicle(){
        System.out.println(brand + " " + speed);
    }
}

class Cars extends Vehicle{
    String model = "Fortuner";
    double price = 50000;

    void displayCar(){
        System.out.println(model + " " + price);
    }
}
class TestMain {
    public static void main(String[] args){
        Cars c1 = new Cars();
        c1.displayCar();
        c1.displayVehicle();
    }
}

