package Unit_3;

public class TriangleArea {
    int a,b,c;

    TriangleArea(int a, int b, int c){
        this.a = a;
        this.b = b;
        this.c = c;
    }
    double s;

    void perimeter(){
        double perimeter = (a+b+c);
        System.out.println("Perimeter of a triangle is " + " " + perimeter);
    }
    void area(){
        s = (a + b + c) / 2.0;
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        System.out.println("Area of a triangle is " + " " + area);
    }
    public static void main(String[] args){
        TriangleArea properties = new TriangleArea(3, 4, 5);
        properties.area();
        properties.perimeter();
    }
}
