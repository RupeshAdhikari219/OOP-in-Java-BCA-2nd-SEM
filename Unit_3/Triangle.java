package Unit_3;

public class Triangle{
    int l,b,h;
    Triangle(){
        l=3;
        b=4;
        h=5;
    }
    void area(){
        int area = (l*b)/2;
        System.out.println("Area of a triangle is " + " " + area);
    }
    void perimeter(){
        int perimeter = l+b+h;
        System.out.println("Perimeter of a triangle is " + " " + perimeter);
    }
    public static void main(String[] args){
        Triangle properties = new Triangle();
        properties.area();
        properties.perimeter();
    }

}


/**
public class Triangle {
    int length, breath, height;

    public static void main(String[] args){
        Triangle Properties = new Triangle();
        Properties.length=3;
        Properties.breath=4;
        Properties.height=5;
        int area = (Properties.length * Properties.breath) / 2;
        int perimeter = Properties.length + Properties.breath + Properties.height;
        System.out.println("Area of Triangle is: " + area);
        System.out.println("Perimeter of Triangle is: " + perimeter);
    }
    
}
**/