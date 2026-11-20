// Write a Java program to generate the Fibonacci series up to n terms using recursive method.
package Assignment.Unit3;

import java.util.Scanner;
public class Fibonacci {
    //Recursion method
    static int fibo(int n) {
        if(n==0)
            return 0;
        else if(n==1)
            return 1;
        else
            return fibo(n-1)+fibo(n-2);
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter number of terms: ");
        int n=sc.nextInt();
        System.out.println("Fibonacci Series: ");
        for(int i=0; i<n; i++)
        {
            System.out.println(fibo(i) + " ");
        }
        sc.close();
    }
}
