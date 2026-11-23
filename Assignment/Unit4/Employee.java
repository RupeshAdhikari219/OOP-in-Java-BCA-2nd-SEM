package Assignment.Unit4;

public class Employee {
    void display(String name, double salary)
    {
        System.out.println("Name:"+ " " + name );
        System.out.println("Salary: "+ " " +salary);
    }
}
class Manager extends Employee{
    @Override 
    void display(String name, double salary)
    {
        super.display(name,salary);

        System.out.println("Manager Departement : IT");
    }

    public static void main(String[] args)
    {
        Employee e1 = new Manager();
        e1.display("Rupesh",200000);
    }
}