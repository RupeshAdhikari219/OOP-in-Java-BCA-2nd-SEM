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

package Unit_4;

public class Animals {
    String name = "Animal";

    void displayAnimal(){
        System.out.println(name);
    }
}
class Dogs extends Animals{
    String sound = "Bark";

    void displayDog(){
        System.out.println(sound);
    }
}
class Cats extends Animals{
    String sound = "Meow";

    void displayCat(){
        System.out.println(sound);
    }
}
class TestAnimals{
    public static void main(String[] args){
        Dogs d1 = new Dogs();
        d1.displayAnimal();
        d1.displayDog();

        Cats c1 = new Cats();
        c1.displayAnimal();
        c1.displayCat();
    }
}
