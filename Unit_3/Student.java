package Unit_3;
public class Student{
    String name;
    int roll;

    public static void main(String[] args){
        Student s1 = new Student();
        s1.name="Rupesh Adhikari";
        s1.roll=219;
        System.out.println("Student Name:" + " " + s1.name);
        System.out.println("Student Roll:" + " " + s1.roll);
    }
}