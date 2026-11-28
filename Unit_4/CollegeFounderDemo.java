package Unit_4;

// Q. Write a Java program to demonstrate the use of the super keyword in method overriding.

class CollegeDemo {
    String name = "BCA Nepal";

    void displayCollege() {
        System.out.println(name);
    }
}

class FounderDemo extends CollegeDemo {

    @Override
    void displayCollege() {
        super.displayCollege();
        System.out.println("Rupesh Adhikari");
    }
}

public class CollegeFounderDemo {
    public static void main(String[] args) {

        FounderDemo obj = new FounderDemo();
        obj.displayCollege();
    }
}