
package Unit_4;

public class Emplos {
    String Ename;
    String Address;
    int age;
    String email;

    void display() {
        System.out.println("Name: " + Ename);
        System.out.println("Address: " + Address);
        System.out.println("Age: " + age);
        System.out.println("Email: " + email);
    }
}

class Manager extends Emplos {

    @Override
    void display() {
        super.display();
    }
}

class Main {
    public static void main(String[] args) {

        Emplos e = new Manager();

        e.Ename = "Rupesh Adhikari";
        e.Address = "Jhapa-5";
        e.age = 19;
        e.email = "rupesh@email.com";

        e.display();
    }
}
