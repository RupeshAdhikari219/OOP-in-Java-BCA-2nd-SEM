package Unit_3;

public class ClassExampleInstance {

    // Instance variables
    String employeeName;
    float employeeSalary;

    // Method
    void setEmployee(String n, float p) {
        employeeName= n;
        employeeSalary= p;
    }

    void getEmployee() {
        System.out.println("Enmployee Name:" + employeeName);
        System.out.println("Employee Salary:" + employeeSalary);
    }

    // Main Method
    public static void main(String[] args) {
        
        ClassExampleInstance employee1 = new ClassExampleInstance();
        ClassExampleInstance employee2 = new ClassExampleInstance();


        employee1.setEmployee("Rupesh Adhikari", 175000.0f);
        employee2.setEmployee("BCA Nepal", 2500000.0f);
        employee1.getEmployee();
        employee2.getEmployee();
    }
}
