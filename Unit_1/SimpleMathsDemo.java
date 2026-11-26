/*
Question: Write a Java program to perform addition, subtraction,
multiplication, and division of two numbers and display the results.
*/
package Unit_1;
public class SimpleMathsDemo {
    public static void main(String[] args) {
        int num1= 10;
        int num2= 7;
        int sum, sub, mul;
        double div;

        sum = num1 + num2;
        sub = num1 - num2;
        mul = num1 * num2;
        div = (double) num1 / num2;

        System.out.println("Sum: " + sum);
        System.out.println("Subtraction: " + sub);
        System.out.println("Multiplication: " +mul);
        System.out.println("Division: " + div);
    }
}
