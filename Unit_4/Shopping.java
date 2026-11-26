/*
Question: Write a Java program to demonstrate method overloading by calculating the total cost of shopping items.

The program should:
1. Create a class named Shopping with multiple methods having the same name calculateCost().
2. Define a method calculateCost(int a) that accepts the price of one item and returns its cost.
3. Define an overloaded method calculateCost(int a, int b) that accepts the prices of two items and returns their total cost.
4. Define another overloaded method calculateCost(int a, int b, int c) that accepts the prices of three items and returns their total cost.
5. Create an object of the Shopping class in the main() method.
6. Call all three overloaded methods with different numbers of arguments.
7. Display the total cost of one item, two items, and three items.

Demonstrate method overloading by changing the number of parameters.
*/
package Unit_4;

public class Shopping {
    
    double calculateCost(int a)
    {
        return a;
    }

    double calculateCost(int a, int b)
    {
        return (a+b);
    }

    double calculateCost(int a, int b, int c)
    {
        return (a+b+c);
    }

    public static void main(String[] args)
    {
        Shopping s1 = new Shopping();

        double oneItem = s1.calculateCost(500);
        double TwoItems = s1.calculateCost(500,200);
        Double ThreeItems = s1.calculateCost(500,200,700);

        System.out.println(oneItem);
        System.out.println(TwoItems);
        System.out.println(ThreeItems);
    }
}
