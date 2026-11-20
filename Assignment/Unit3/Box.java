/* Java program to demonstrate constructor overloading using a class box. 
   Calculate volume using:
    1. Default constructor
    2. Parameterized constructor
    3. Single parameter constructor to create cube
*/

package Assignment.Unit3;

public class Box {
    double length, breath, height;

    // Default constructor
    Box(){
        length = 10;
        breath = 5;
        height = 7;
    }

    // Parameterized constructor
    Box(double l, double b, double h){
        length = l;
        breath = b;
        height = h;
    }

    // Constructor to create cube
    Box(double side){
        length = side;
        breath = side;
        height = side;
    }

    // Method to calculate volume
    void calculateVolume(){
        double volume = length * breath * height;
        System.out.println("Volume of a Box is " + " " + volume);
    }

    public static void main(String[] args){

        // Creating an object using default constructor
        Box b1 = new Box();
        b1.calculateVolume();

        // Creating an object using parameterized constructor
        Box b2 = new Box(2,6,10);
        b2.calculateVolume();

        // Creating an object using cube constructor
        Box b3 = new Box(5);
        b3.calculateVolume();
    }
}
