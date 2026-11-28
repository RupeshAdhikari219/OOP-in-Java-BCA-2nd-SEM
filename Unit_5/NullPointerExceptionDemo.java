package Unit_5;

// Write a Java program to demonstrate NullPointerException using try-catch.

public class NullPointerExceptionDemo {
    public static void main(String[] args) {

        String s = null;

        try {
            System.out.println(s.toUpperCase());
        }
        catch (NullPointerException e) {
            System.out.println("\nNull cant be created");
        }
        System.out.println("Program Completed");
    }
}