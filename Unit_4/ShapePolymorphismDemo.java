package Unit_4;

// Q. Write a Java program to demonstrate method overriding and runtime polymorphism using Shape and Square classes.

class ShapeDemo {

    void draw() {
        System.out.println("I do not know the type of shape");
    }
}

class SquareDemo extends ShapeDemo {

    @Override
    void draw() {
        System.out.println("It is a Square Shape");
    }
}

public class ShapePolymorphismDemo {
    public static void main(String[] args) {

        ShapeDemo obj = new SquareDemo();

        obj.draw();
    }
}