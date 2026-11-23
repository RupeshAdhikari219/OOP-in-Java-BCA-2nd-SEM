package Unit_4;

public class Shape {
    
    void draw()
    {
        System.out.println("I do not know the type of shape");
    }
}
class Square extends Shape{

    @Override 
    void draw()
    {
        System.out.println("It is a Square Shape");
    }
}
class Demo {
    public static void main(String[] args) {
        Shape r = new Square();
        r.draw();
    }
}