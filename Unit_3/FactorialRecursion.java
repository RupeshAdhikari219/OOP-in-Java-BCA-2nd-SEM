/*
Question: Write a Java program to find the factorial of a given number using recursion.

The program should:
1. Create a recursive method named factorial() that accepts an integer as an argument.
2. Use a base condition to return 1 when the number is 0 or 1.
3. Calculate the factorial by calling the factorial() method recursively.
4. Use the Scanner class to accept a number from the user.
5. Display the factorial of the entered number.
*/
package Unit_3;

import java.util.Scanner;
public class FactorialRecursion {
    // Recursive method
    static int factorial(int n) {
        if(n==0 || n==1)
            return 1;
        else
            return n * factorial(n-1);
    }
    public static void main(String[] args) {
      //  int num=5;
      //  int result = factorial(num);
      //  System.out.println("Factorial of " + num + " is: " + result);
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter any number for factorial: ");
        int n = sc.nextInt();

        int result = factorial(n);
        System.out.println("Factoraial of " + n +"is :" + result);
        sc.close();

    }
}
