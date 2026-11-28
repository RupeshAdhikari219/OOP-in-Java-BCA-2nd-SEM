package Unit_4;

// Q. Write a Java program to demonstrate the use of the super keyword to access parent class variables.

class UniversityDemo {
    String name = "This is a University";

    void showUniversityDetails() {
        System.out.println(name);
    }
}

class CollegeDemo extends UniversityDemo {
    String name = "This is a College";

    @Override
    void showUniversityDetails() {
        System.out.println(name);
        System.out.println(super.name);
    }
}

public class SuperVariableDemo {
    public static void main(String[] args) {

        CollegeDemo obj = new CollegeDemo();

        obj.showUniversityDetails();
    }
}