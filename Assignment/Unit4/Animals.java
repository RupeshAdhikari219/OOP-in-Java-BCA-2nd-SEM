/*
Question: Write a Java program to demonstrate hierarchical inheritance using an Animal class.

The program should:
1. Create a parent class named Animal with a data member name and a method displayAnimal() to display the animal name.
2. Create two child classes, Dog and Cat, that inherit from the Animal class.
3. Define a data member sound in both child classes to represent their respective sounds.
4. Create separate methods displayDog() and displayCat() to display the sounds of the respective animals.
5. Create a main() method to create objects of both child classes.
6. Access the parent class method and respective child class methods using their objects.

Demonstrate how two different child classes inherit properties and methods from a single parent class.
*/

package Assignment.Unit4;

public class Animals {
    String name = "Animal";

    void displayAnimal(){
        System.out.println(name);
    }
}
class Dog extends Animals{
    String sound = "Bark";

    void displayDog(){
        System.out.println(sound);
    }
}
class Cat extends Animals{
    String sound = "Meow";

    void displayCat(){
        System.out.println(sound);
    }
}
class TestAnimals{
    public static void main(String[] args){
        Dog d1 = new Dog();
        d1.displayAnimal();
        d1.displayDog();

        Cat c1 = new Cat();
        c1.displayAnimal();
        c1.displayCat();
    }
}
