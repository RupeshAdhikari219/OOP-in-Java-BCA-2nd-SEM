package Unit_4;

// Q. Write a Java program to demonstrate method overloading using different parameter lists.

public class MethodOverloadingDemo {

    int add() {
        int a = 10, b = 20, c;
        c = a + b;
        return c;
    }

    void add(int x, int y) {
        int sum = x + y;
        System.out.println(sum);
    }

    void add(int x, double y) {
        double sum = x + y;
        System.out.println(sum);
    }

    public static void main(String[] args) {

        MethodOverloadingDemo obj = new MethodOverloadingDemo();

        System.out.println(obj.add());
        obj.add(20, 30);
        obj.add(20, 30.3);
    }
}