package Unit_4;

// Q. Write a Java program to demonstrate method overriding using inheritance and runtime polymorphism.

class BankDemo {
    void interestRate() {
        int rate = 5;
        System.out.println(rate + "%");
    }
}

class NabilBankDemo extends BankDemo {

    @Override
    void interestRate() {
        int rate = 8;
        System.out.println(rate + "%");
    }
}

public class BankMethodOverriding {
    public static void main(String[] args) {

        BankDemo nb = new NabilBankDemo();

        nb.interestRate();
    }
}