package Unit_4;

// Q. Write a Java program to demonstrate how Java implicitly invokes the parent class constructor using super() during constructor chaining in inheritance.

class VehicleDemo {
    VehicleDemo() {
        System.out.println("Vehicle is created");
    }
}

class BikeDemo extends VehicleDemo {
    int speed;

    BikeDemo(int speed) {
        this.speed = speed;
        System.out.println(speed);
    }
}

public class ImplicitSuperDemo {
    public static void main(String[] args) {

        BikeDemo obj = new BikeDemo(10);
    }
}