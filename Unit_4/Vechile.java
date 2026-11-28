/* Question:
    Write a Java program to demonstrate method overriding 
    and runtime polymorphism using Vehicle, Car, and 
    Bike classes.
*/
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
class Bikes extends Vechile {
    void Start()
    {
        System.out.println("Bike Starts with a Self-Start button");
    }
}
class Display {
    public static void main(String[] args) {
        Vechile v1 = new Car();
        v1.Start();
        Vechile v2 = new Bikes();
        v2.Start();
        
    }
}