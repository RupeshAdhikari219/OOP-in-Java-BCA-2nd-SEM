package Unit_4;

// Q. Write a Java program to demonstrate runtime polymorphism using interfaces.

interface PaymentInterface {
    void makePayment();
}

class EsewaPayment implements PaymentInterface {

    public void makePayment() {
        System.out.println("Payment made through esewa");
    }
}

class KhaltiPayment implements PaymentInterface {

    public void makePayment() {
        System.out.println("Payment made through Khalti");
    }
}

public class PaymentInterfaceDemo {
    public static void main(String[] args) {

        PaymentInterface obj1 = new EsewaPayment();
        obj1.makePayment();

        PaymentInterface obj2 = new KhaltiPayment();
        obj2.makePayment();
    }
}