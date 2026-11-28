package Unit_4;

// Q. Write a Java program to demonstrate multilevel inheritance using Person, Student, and Result classes.

class PersonDemo {
    String name = "Rupesh";

    void displayPersonDetails() {
        System.out.println(name);
    }
}

class StudentDemo extends PersonDemo {
    int roll = 101;

    void displayStudentDetails() {
        System.out.println(roll);
    }
}

public class MultilevelInheritanceResult extends StudentDemo {
    float marks = 93.5f;

    void displayResultDetails() {
        System.out.println(marks);
    }

    public static void main(String[] args) {

        MultilevelInheritanceResult obj = new MultilevelInheritanceResult();

        obj.displayPersonDetails();
        obj.displayStudentDetails();
        obj.displayResultDetails();
    }
}