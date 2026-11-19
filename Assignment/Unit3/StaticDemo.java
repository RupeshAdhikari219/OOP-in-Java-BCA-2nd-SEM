// Java program to demonstrate the use of static keyword

package Assignment.Unit3;

public class StaticDemo {
    
    //Static Fields
    static String youtube = "BCA Nepal";

    //Static Method
    static void display(){
        System.out.println("Yotube channle name: "+ youtube);
    }

    public static void main(String[] args)
    {
        //Accessing static fields
        System.out.println("Youtube channle name: " + StaticDemo.youtube);

        // Calling static method
        StaticDemo.display();
    }
}
