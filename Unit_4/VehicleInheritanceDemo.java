package Unit_4;

// Q. Write a Java program to demonstrate single inheritance using a Vehicle class.

class VehicleParent {
    String brand = "Toyota";
    int speed = 120;

    void displayVehicleDetails() {
        System.out.println(brand + " " + speed);
    }
}

class CarChild extends VehicleParent {
    String model = "Fortuner";
    double price = 50000;

    void displayCarDetails() {
        System.out.println(model + " " + price);
    }
}

public class VehicleInheritanceDemo {
    public static void main(String[] args) {
        CarChild c1 = new CarChild();

        c1.displayCarDetails();
        c1.displayVehicleDetails();
    }
}