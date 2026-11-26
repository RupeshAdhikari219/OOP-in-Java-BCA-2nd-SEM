/*
Question: Write a Java program to demonstrate method overloading.

The program should:
1. Create a class named OverLoading with multiple methods having the same name add().
2. Define a method add() without parameters that adds two predefined integer numbers and returns the result.
3. Define an overloaded method add(int x, int y) that accepts two integer arguments, calculates their sum, and displays the result.
4. Define another overloaded method add(int x, double y) that accepts one integer and one double argument, calculates their sum, and displays the result.
5. Create an object of the OverLoading class in the main() method.
6. Call all three overloaded methods and display their respective results.

Demonstrate how method overloading allows multiple methods to have the same name with different parameter lists.
*/
package Unit_4;

public class OverLoading {
    int add()
    {
        int a=10,b=20,c;
        c=a+b;
        return c;
    }
    void add(int x,int y)
    {
        int c=x+y;
        System.out.println(c);
    }
    void add(int x, double y)
    {
        double c=x+y;
        System.out.println(c);
    }
    public static void main(String[] args)
    {
        OverLoading obj = new OverLoading();

        System.out.println(obj.add());
        obj.add(20,30);
        obj.add(20,30.3);
    }
}
