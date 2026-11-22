package Assignment.Unit4;

public class Animal {
    String name = "Animal";

    void displayAnimal(){
        System.out.println(name);
    }
}
class Dog extends Animal{
    String sound = "Bark";

    void displayDog(){
        System.out.println(sound);
    }
}
class Cat extends Animal{
    String sound = "Meow";

    void displayCat(){
        System.out.println(sound);
    }
}
class TestAnimal{
    public static void main(String[] args){
        Dog d1 = new Dog();
        d1.displayAnimal();
        d1.displayDog();

        Cat c1 = new Cat();
        c1.displayAnimal();
        c1.displayCat();
    }
}
