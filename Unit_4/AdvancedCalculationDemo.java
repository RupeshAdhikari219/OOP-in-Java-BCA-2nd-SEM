package Unit_4;

// Q. Write a Java program to demonstrate method overloading and inheritance.

class BasicCalculationDemo {

    double calculateSum(int a, int b) {
        int sum = a + b;
        return sum;
    }
}

public class AdvancedCalculationDemo extends BasicCalculationDemo {

    double calculateSum(int a, int b, int c) {
        int sum = a + b + c;
        return sum;
    }

    double calculateSum(int a, double b) {
        double sum = a + b;
        return sum;
    }

    public static void main(String[] args) {

        AdvancedCalculationDemo obj = new AdvancedCalculationDemo();

        System.out.println(obj.calculateSum(5, 6));
        System.out.println(obj.calculateSum(5, 7, 9));
        System.out.println(obj.calculateSum(9, 6.7));
    }
}