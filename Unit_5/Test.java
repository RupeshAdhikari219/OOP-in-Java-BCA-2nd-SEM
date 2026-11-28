package Unit_5;

public class Test {
    public static void main(String[] args) {

        System.out.println("\nMain Method Started");
        int a=5,b=0,c;
        try{
        c = a/b;
        System.out.println(c);
        }
        catch(ArithmeticException e)
        {
            System.out.println("Can`t divide by zero");
        }
        System.out.println("End of Main Method\n");
    }
}
