package Unit_4;

public class Calculation {
    double Calculate(int a, int b)
    {
        int sum = ( a + b );
        return sum;
    }
}
class AdvanceCalculation extends Calculation{
    double Calculate(int a, int b, int c)
    {
        int sum = ( a + b + c );
        return sum;
    }
    double Calculate(int a, double b)
    {
        double sum = (a + b);
        return sum;
    }
    public static void main(String[] args)
    {
        AdvanceCalculation c1 = new AdvanceCalculation();

        System.out.println(c1.Calculate(5, 6));
        System.out.println(c1.Calculate(5, 7 ,9));
        System.out.println(c1.Calculate(9, 6.7));
    }
}