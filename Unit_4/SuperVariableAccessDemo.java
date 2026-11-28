package Unit_4;

// Q. Write a Java program to demonstrate the use of the super keyword to access parent class variables.

class SuperUniversity {
    String name = "This is a University";

    void showUniversityDetails() {
        System.out.println(name);
    }
}

class SuperCollege extends SuperUniversity {
    String name = "This is a College";

    @Override
    void showUniversityDetails() {
        System.out.println(name);
        System.out.println(super.name);
    }
}

public class SuperVariableAccessDemo {
    public static void main(String[] args) {

        SuperCollege obj = new SuperCollege();

        obj.showUniversityDetails();
    }
}