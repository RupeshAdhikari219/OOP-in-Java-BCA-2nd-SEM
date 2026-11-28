package Unit_4;

// Q. Write a Java program to demonstrate single, multilevel, and hierarchical inheritance using the extends keyword.

class ComputerDemo {
    void displayComputer() {
        System.out.println("Computer is an electronic Device.");
    }
}

// Single Inheritance
class KeyboardDemo extends ComputerDemo {
    void displayKeyboard() {
        System.out.println("Keyboard is an input device.");
    }
}

// Multilevel Inheritance
class KeyboardTypesDemo extends KeyboardDemo {
    void displayWirelessKeyboard() {
        System.out.println("This is a Wireless Keyboard.");
    }
}

// Hierarchical Inheritance
class MouseDemo extends ComputerDemo {
    void displayMouse() {
        System.out.println("This is a Wireless Mouse");
    }
}

public class TypesOfInheritanceDemo {
    public static void main(String[] args) {

        System.out.println("\nSingle Inheritance:");
        KeyboardDemo obj1 = new KeyboardDemo();
        obj1.displayComputer();
        obj1.displayKeyboard();

        System.out.println("\nMultilevel Inheritance:");
        KeyboardTypesDemo obj2 = new KeyboardTypesDemo();
        obj2.displayComputer();
        obj2.displayKeyboard();
        obj2.displayWirelessKeyboard();

        System.out.println("\nHierarchical Inheritance:");
        MouseDemo obj3 = new MouseDemo();
        obj3.displayComputer();
        obj3.displayMouse();
    }
}