/*  **Question:**
Write a Java program to demonstrate single, multilevel,
and hierarchical inheritance. Create suitable classes using 
the `extends` keyword and demonstrate code reusability 
by accessing the inherited methods of the superclass.
*/
package Unit_4;

class Computer {
    void character()
    {
        System.out.println("Computer is an electronic Device.");
    }
}
// Single Inheritance: Keyboard inherits Computer
class Keyboard extends Computer {
    void types()
    {
        System.out.println("Keyboard is an input device.");
    }
}
// Multilevel Inheritance: KeyboardTypes inherits Keyboard
class KeyboardTypes extends Keyboard {
    void wireless()
    {
        System.out.println("This is a Wireless Keyboard.");
    }

}
// Hierarchical Inheritance : Mouse inherits Computer
class Mouse extends Computer {
    void type()
    {
        System.out.println("This is a Wireless Mouse");
    }
}
public class InheritanceLab {
    public static void main(String[] args)
    {   
        System.out.println("\nSingle Inheritance:");
        Keyboard s = new Keyboard();
        s.character();
        s.types();


        System.out.println("\nMultilevel Inheritance:");
        KeyboardTypes k = new KeyboardTypes();
        k.character();
        k.types();
        k.wireless();

        System.out.println("\nHierarchical Inheritance:");
        Mouse m = new Mouse();
        m.character();
        m.type();
    }
}
