package Unit_4;

public class Animal {
    String name = "animal";
}

class Dog extends Animal{
    String name = "dog";

    void display(){
      System.out.println(name);
      System.out.println(super.name);
    }
    public static void main(String[] args)
    {
        Dog d1 = new Dog();

        d1.display();
    }
}
