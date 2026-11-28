package Unit_4;

// Q. Write a Java program to demonstrate method overriding and runtime polymorphism using Vehicle, Car, and Bike classes.

class RuntimeVehicle {
    void startVehicle() {
        System.out.println("Vehicle is Starting");
    }
}

class RuntimeCar extends RuntimeVehicle {

    @Override
    void startVehicle() {
        System.out.println("Car Starts with a Key");
    }
}

class RuntimeBike extends RuntimeVehicle {

    @Override
    void startVehicle() {
        System.out.println("Bike Starts with a Self-Start button");
    }
}

public class VehicleRuntimePolymorphism {
    public static void main(String[] args) {

        RuntimeVehicle obj1 = new RuntimeCar();
        obj1.startVehicle();

        RuntimeVehicle obj2 = new RuntimeBike();
        obj2.startVehicle();
    }
}