package Unit_4;

public class Person {
    String name = "Rupesh";

    void displayPerson(){
        System.out.println(name);
    }
}
class Student extends Person{
    int roll = 101;

    void displayStudent(){
        System.out.println(roll);
    }
}
class Result extends Student{
    float marks = 93.5f;

    void displayResult(){
        System.out.println(marks);
    }

    public static void main(String[] args){
        Result r1 = new Result();

        r1.displayPerson();
        r1.displayStudent();
        r1.displayResult();
    }
}
