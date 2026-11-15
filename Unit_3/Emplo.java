package Unit_3;
public class Emplo{
    String name;
    int id, salary;

    Emplo(String name, int id, int salary){
        this.name=name;
        this.id=id;
        this.salary=salary;
    }
    void display(){
        System.out.println("Employee Name:" + " " + name);
        System.out.println("Employee ID:" + " " + id); 
        System.out.println("Employee Salary:" + " " + salary);
    }
    public static void main(String[] args){
        Emplo e1 = new Emplo("Rupesh Adhikari", 219, 50000);
        Emplo e2 = new Emplo("BCA Nepal", 220, 60000);
        e1.display();
        e2.display();
    }
}