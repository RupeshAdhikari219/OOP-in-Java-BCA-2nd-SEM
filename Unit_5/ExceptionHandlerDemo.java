package Unit_5;

// Q. Write a Java program to demonstrate multiple exception handling using separate try-catch blocks and finally block.

public class ExceptionHandlerDemo {

    public static void main(String[] args) {
        try {
            int arr[] = {10, 20, 30};
            System.out.println(arr[8]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("\nArray Index is out of Bounds");
        }

        try {
            int a = 7, b = 0;
            int c = a / b;
            System.out.println(c);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by Zero");
        }

        try {
            String str = null;
            System.out.println(str.length());
        }
        catch (NullPointerException e) {
            System.out.println("Null Cannot be created ");
        }
        finally {
            System.out.println("\nEnd of Program");
        }
    }
}