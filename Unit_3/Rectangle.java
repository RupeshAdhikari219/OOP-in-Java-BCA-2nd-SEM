// Java program to demonstrate the use of parameterized constructor in a class rectangle.
package Unit_3;

public class Rectangle {
    int length, breath;

    Rectangle(int l, int b){
        length = l;
        breath = b;
    }

    void Area(){
        int area = length * breath;
        System.out.println("Area of a rectangle is " + " " + area);
    }
    public static void main(String[] args){
        Rectangle a1 = new Rectangle(4,5);
        a1.Area();
        Rectangle a2 = new Rectangle(5,8);
        a2.Area();
    }
}
