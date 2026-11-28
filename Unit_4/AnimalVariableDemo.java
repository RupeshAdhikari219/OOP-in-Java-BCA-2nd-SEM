package Unit_4;

// Q. Write a Java program to demonstrate the use of super keyword to access the parent class variable.

public class AnimalVariableDemo {
    String name = "animal";
}

class DogVariableDemo extends AnimalVariableDemo {
    String name = "dog";

    void displayName() {
        System.out.println(name);
        System.out.println(super.name);
    }

    public static void main(String[] args) {
        DogVariableDemo obj = new DogVariableDemo();

        obj.displayName();
    }
}