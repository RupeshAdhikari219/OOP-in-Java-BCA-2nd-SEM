package Assignment.Unit4;

public class OverLoading {
    int add()
    {
        int a=10,b=20,c;
        c=a+b;
        return c;
    }
    void add(int x,int y)
    {
        int c=x+y;
        System.out.println(c);
    }
    void add(int x, double y)
    {
        double c=x+y;
        System.out.println(c);
    }
    public static void main(String[] args)
    {
        OverLoading obj = new OverLoading();

        System.out.println(obj.add());
        obj.add(20,30);
        obj.add(20,30.3);
    }
}
