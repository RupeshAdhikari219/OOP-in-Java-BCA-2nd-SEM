package Assignment.Unit3;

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
