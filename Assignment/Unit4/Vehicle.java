package Assignment.Unit4;

public class Vehicle {
    String brand = "Toyota";
    int speed = 120;

    void displayVehicle(){
        System.out.println(brand + " " + speed);
    }
}

class Car extends Vehicle{
    String model = "Fortuner";
    double price = 50000;

    void displayCar(){
        System.out.println(model + " " + price);
    }

    public static void main(String[] args){

        Car c1 = new Car();

        c1.displayCar();
        c1.displayVehicle();
    }
}

