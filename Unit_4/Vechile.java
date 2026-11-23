package Unit_4;

public class Vechile {
    void Start()
    {
        System.out.println("Vehicle is Starting");
    }
}
class Car extends Vechile {
    void Start()
    {
        System.out.println("Car Starts with a Key");
    }
}
class Bike extends Vechile {
    void Start()
    {
        System.out.println("Bike Starts with a Self-Start button");
    }
}
class Display {
    public static void main(String[] args) {
        Vechile v1 = new Car();
        v1.Start();
        Vechile v2 = new Bike();
        v2.Start();
        
    }
}