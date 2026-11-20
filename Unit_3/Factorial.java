// write a programme in Java to find factorial of given number by using recursion.

package Unit_3;

import java.util.Scanner;
public class Factorial {
    // Recursive method to calculate factorial
    static int factorial(int n) {
        if(n==0 || n==1){
            return 1;
        }
        else{
            return n*factorial(n-1);
        }
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number for factorial calculation:");
        int num = sc.nextInt();
        int result = factorial(num);
        System.out.println("Factorial of " + num + " is " + result);
        sc.close();
    }
}
