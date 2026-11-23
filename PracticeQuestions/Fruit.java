/*
    Create a base class Fruit with attributes name, taste, and size.
    Define an eat() method.
    Create child classes Apple and Orange.
    Override the eat() method in both child classes to describe each fruit.
    Create objects and call their methods.
*/
package PracticeQuestions;

public class Fruit {
    String name;
    String taste;
    String size;

    void eat()
    {
        System.out.println("Name:"+ " "+ name);
        System.out.println("Taste:"+ " "+taste);
        System.out.println("size:"+ " "+size);
    }
}
class Apple extends Fruit {
    @Override 
    void eat()
    {
        super.eat();
        System.out.println("One Apple a day keeps the doctor away");
        System.out.println("But wont keep the Nurse away");
    }
}
class Orange extends Fruit {
    @Override 
    void eat()
    {
        super.eat();
        System.out.println("Mango are good in taste");
        System.out.println("But Ai mango video will over take your feed ");
    }
}
class Test {
    public static void main(String[] args){
    Fruit f1 = new Apple();
    f1.name = "Apple";
    f1.taste = "sweet";
    f1.size = "medium";
    f1.eat();
    
    System.out.println();
    
    Fruit f2 = new Orange();
    f2.name = "Orange";
    f2.taste = "sweet";
    f2.size = "medium";
    f2.eat();
    }
}