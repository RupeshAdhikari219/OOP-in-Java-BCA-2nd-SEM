package Unit_4;

public class Employee {
String name = "Rupesh";
double salary = 30000;

void displayDetails(){
    System.out.println(name + " " + salary);
}
}
class Manager extends Employee{
    String department = "IT";

    public static void main(String[] args){

        Manager m1 = new Manager();
        m1.displayDetails();
        System.out.println(m1.department);
    }
}
