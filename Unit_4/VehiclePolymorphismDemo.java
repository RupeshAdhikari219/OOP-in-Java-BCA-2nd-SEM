package Unit_4;

// Q. Write a Java program to demonstrate method overriding and runtime polymorphism using Vehicle, Car, and Bike classes.

class VehicleDemo {
    void startVehicle() {
        System.out.println("Vehicle is Starting");
    }
}

class CarDemo extends VehicleDemo {

    @Override
    void startVehicle() {
        System.out.println("Car Starts with a Key");
    }
}

class BikeDemo extends VehicleDemo {

    @Override
    void startVehicle() {
        System.out.println("Bike Starts with a Self-Start button");
    }
}

public class VehiclePolymorphismDemo {
    public static void main(String[] args) {

        VehicleDemo obj1 = new CarDemo();
        obj1.startVehicle();

        VehicleDemo obj2 = new BikeDemo();
        obj2.startVehicle();
    }
}