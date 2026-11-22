package Unit_4;

public class Area {

    double calculateArea(int l,int b)
    {
        double area = l*b;
        return area;
    }

    double calculateArea(int s)
    {
        double area = s*s;
        return area;
    }

    public static void main(String[] args)
    {
        Area a1 = new Area();
        double rectangle = a1.calculateArea(3,4);
        double square = a1.calculateArea(5);

        System.out.println(rectangle);
        System.out.println(square);
    }
}

