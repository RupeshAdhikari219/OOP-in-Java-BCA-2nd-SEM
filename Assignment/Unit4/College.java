package Assignment.Unit4;

public class College {
    String name = "BCA Nepal";

    void display()
    {
        System.out.println(name);
    }
}
class Founder extends College {
    
    void display()
    {
        super.display();
        System.out.println("Rupesh Adhikari");
    }
}
class Test {
    public static void main(String[] args) {
        Founder f1 = new Founder();
        f1.display();
    }
}
