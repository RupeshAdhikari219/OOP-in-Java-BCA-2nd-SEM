package Assignment.Unit3;

public class NestedClass {
    
    //Outer class Member
    String name="Rupesh Adhikari";

    // Inner class
    lass InnerClass{

        // method of inner class
        void display(){

            // accessing outer class member
            System.out.println("Name: "+name);
        }
    }

    public static void main(String[] args){

        // Creating object of outer class
        NestedClass outer = new NestedClass();
        
        // Creating object of inner class
        InnerClass inner = outer.new InnerClass();
        inner.display();
    }
}
