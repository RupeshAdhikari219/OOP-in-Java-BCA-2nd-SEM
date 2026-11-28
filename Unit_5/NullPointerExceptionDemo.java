package Unit_5;

// Q. Write a Java program to demonstrate NullPointerException using try-catch.

public class NullPointerExceptionDemo {
    public static void main(String[] args) {

        String str = null;

        try {
            System.out.println(str.toUpperCase());
        }
        catch (NullPointerException e) {
            System.out.println("\nNull cant be created");
        }
        System.out.println("Program Completed");
    }
}