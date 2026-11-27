/*
    Write a Java program to demonstrate how Java implicitly invokes the 
    parent class constructor using `super()` during constructor chaining in inheritance.
*/

package Unit_4;

class Vehicle{
    Vehicle(){
        System.out.println("Vehicle is created");
    }
}
class Bike extends Vehicle{
    int speed;
    Bike(int speed){
        this.speed = speed;
        System.out.println(speed);
    }
}

public class Super{
    public static void main(String[] args)
    {
        Bike b = new Bike(10);
    }
}
