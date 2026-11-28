package Unit_4;

// Q. Write a Java program to demonstrate method overloading by calculating the total cost of shopping items.

public class ShoppingCostOverloading {

    double calculateCost(int price) {
        return price;
    }

    double calculateCost(int price1, int price2) {
        return price1 + price2;
    }

    double calculateCost(int price1, int price2, int price3) {
        return price1 + price2 + price3;
    }

    public static void main(String[] args) {

        ShoppingCostOverloading obj = new ShoppingCostOverloading();

        double oneItem = obj.calculateCost(500);
        double twoItems = obj.calculateCost(500, 200);
        double threeItems = obj.calculateCost(500, 200, 700);

        System.out.println(oneItem);
        System.out.println(twoItems);
        System.out.println(threeItems);
    }
}