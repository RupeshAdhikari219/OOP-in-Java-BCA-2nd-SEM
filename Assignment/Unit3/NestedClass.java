package Assignment.Unit3;

        // Write a program to demonstrate the concept of nested(inner) class accessing the outer class member from inner class.


public class NestedClass {
    
    //Outer class Member
    String name="Rupesh Adhikari";

    int age=25;

    // Inner class
    class InnerClass{

        // method of inner class
        void display(){

            // accessing outer class member
            System.out.println("Name: "+name);
            System.out.println("Age: "+age);
        }
    }

    public static void main(String[] args){

        // Creating object of outer class
        NestedClass outer = new NestedClass();
        
        // Creating object of inner class
        NestedClass.InnerClass inner = outer.new InnerClass();
        inner.display();
    }
}
