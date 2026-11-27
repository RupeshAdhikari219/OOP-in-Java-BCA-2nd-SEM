/*
 * 1. Create an interface named Payment.
 * 2. Declare an abstract method makePayment().
 * 3. Create two classes: Esewa and Khalti that implement Payment.
 * 4. In the Esewa class, implement makePayment() to print
 *    "Payment made through eSewa".
 * 5. In the Khalti class, implement makePayment() to print
 *    "Payment made through Khalti".
 * 6. Create objects of both classes and call their methods.
 * 7. Demonstrate runtime polymorphism using interface references.
 */
package Unit_4;
interface Payment {
    void makePayment();
} 
class Esewa implements Payment{
    public void makePayment()
    {
        System.out.println("Payment made through esewa");
    } 
}
class Khalti implements Payment{
    public void makePayment()
    {
        System.out.println("Payment made through Khalti");
    }
}
class MainPayment {
public static void main(String[] args){
    Payment r = new Esewa();
    r.makePayment();
    Payment r2 = new Khalti();
    r2.makePayment();
}
}