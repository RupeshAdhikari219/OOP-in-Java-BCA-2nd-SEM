package Unit_4;

// Q. Write a Java program to demonstrate interface inheritance using the extends keyword.

interface FirstInterface {
    void display1();
}

interface SecondInterface extends FirstInterface {
    void display2();
}

public class InterfaceExtensionDemo implements SecondInterface {

    @Override
    public void display1() {
        System.out.println("Interface One");
    }

    @Override
    public void display2() {
        System.out.println("Interface Two");
    }

    public static void main(String[] args) {
        InterfaceExtensionDemo obj = new InterfaceExtensionDemo();

        obj.display1();
        obj.display2();
    }
}