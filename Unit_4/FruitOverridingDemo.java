package Unit_4;

// Q. Write a Java program to demonstrate method overriding using inheritance with Fruit, Apple, and Orange classes.

class FruitDemo {
    String name;
    String taste;
    String size;

    void eat() {
        System.out.println("Name: " + name);
        System.out.println("Taste: " + taste);
        System.out.println("Size: " + size);
    }
}

class AppleDemo extends FruitDemo {

    @Override
    void eat() {
        super.eat();
        System.out.println("One Apple a day keeps the doctor away");
        System.out.println("But won't keep the Nurse away");
    }
}

class OrangeDemo extends FruitDemo {

    @Override
    void eat() {
        super.eat();
        System.out.println("Mango are good in taste");
        System.out.println("But AI mango video will overtake your feed");
    }
}

public class FruitOverridingDemo {
    public static void main(String[] args) {

        FruitDemo obj1 = new AppleDemo();

        obj1.name = "Apple";
        obj1.taste = "sweet";
        obj1.size = "medium";

        obj1.eat();

        System.out.println();

        FruitDemo obj2 = new OrangeDemo();

        obj2.name = "Orange";
        obj2.taste = "sweet";
        obj2.size = "medium";

        obj2.eat();
    }
}