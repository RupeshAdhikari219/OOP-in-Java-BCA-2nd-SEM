package Unit_3;

import java.util.Scanner;
public class Area {
        int l,b;

        Area(int l, int b){
            this.l=l;
            this.b=b;
        }
        int returnArea(){
            int area = l*b;
            return area;
        }
            public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter length and breath of a rectangle");
            int l = sc.nextInt();
            int b = sc.nextInt();
            Area a = new Area(l,b);
            int area = a.returnArea();
            System.out.println("Area of a rectangle is " + " " + area);
            sc.close();
            
            }
}
