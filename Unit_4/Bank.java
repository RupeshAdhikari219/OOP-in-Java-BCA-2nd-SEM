/*
Question: Write a Java program to demonstrate method overriding using inheritance.

The program should:
1. Create a parent class named Bank with a method interestRate() that displays the interest rate as 5%.
2. Create a child class named NabilBank that inherits from the Bank class.
3. Override the interestRate() method in the NabilBank class to display the interest rate as 8%.
4. Use the @Override annotation to indicate method overriding.
5. Create a parent class reference to refer to the child class object.
6. Call the interestRate() method using the parent class reference and demonstrate runtime polymorphism.
*/
package Unit_4;

public class Bank {
    void interestRate()
    {
        int rate = 5;
        System.out.println(rate + "%");
    }
}
class NabilBank extends Bank {
    @Override 
    void interestRate()
    {
        int rate = 8;
        System.out.println(rate + "%");
    }
}
class Demo {
    public static void main(String[] args){
        Bank nb = new NabilBank();
        nb.interestRate();
    }
}