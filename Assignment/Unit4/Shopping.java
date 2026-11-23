package Assignment.Unit4;

public class Shopping {
    
    double calculateCost(int a)
    {
        return a;
    }

    double calculateCost(int a, int b)
    {
        return (a+b);
    }

    double calculateCost(int a, int b, int c)
    {
        return (a+b+c);
    }

    public static void main(String[] args)
    {
        Shopping s1 = new Shopping();

        double oneItem = s1.calculateCost(500);
        double TwoItems = s1.calculateCost(500,200);
        Double ThreeItems = s1.calculateCost(500,200,700);

        System.out.println(oneItem);
        System.out.println(TwoItems);
        System.out.println(ThreeItems);
    }
}
