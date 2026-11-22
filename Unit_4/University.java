package Unit_4;

public class University {
    String name = "This is a University";

    void showDetails()
    {
        System.out.println(name);
    }
}
class Child extends University{
    String name = "This is a College";

    void showDetails()
    {
        System.out.println(name);
        System.out.println(super.name);
    }
}
class Test{
    public static void main(String[] args) {
        Child c1 = new Child();
        c1.showDetails();
    }
}
