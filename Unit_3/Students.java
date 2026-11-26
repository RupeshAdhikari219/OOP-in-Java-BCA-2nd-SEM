/*
Question: Write a Java program to create a Student class that stores student details such as roll number, name, and marks obtained in five subjects.

The program should:
1. Use a parameterized constructor to initialize student details.
2. Use the `this` keyword to distinguish instance variables from constructor parameters.
3. Create a method to calculate the total marks obtained.
4. Create a method to calculate the percentage.
5. Create a method to calculate and display the grade based on the percentage.
6. Create a method to display the complete student details, including subject-wise marks, total marks, percentage, and grade.

Create an object of the Student class in the main() method and display the student's result.
*/
package Unit_3;

public class Students {
    private int roll;
    private String name;
    private int marks[] = new int[5];

    // constructor
    Students(int roll, String name, int marks[]){
        this.roll=roll;
        this.name=name;
        for(int i=0; i<5; i++){
            this.marks[i]=marks[i];
        }
    }

    // method to calculate total marks
    public int totalMarks(){
        int total=0;
        for(int i=0;i<5;i++){
            total+=marks[i];
        }
        return total;
    }

    // method to calculate Percentage
    public double percentage(){
        double per =(totalMarks()/5);
        return per;
    }

    // method to calculate Grade
    public void grade(){
        double per = percentage();
        if(per<40)
            System.out.println("Grade: Fail");
        else if(per<50)
            System.out.println("Grade: C");
        else if(per<60)
            System.out.println("Grade: C+");
        else if(per<70)
            System.out.println("Grade: B");
        else if(per<80)
            System.out.println("Grade: B+");
        else if(per<90)
            System.out.println("Grade: A");
        else
            System.out.println("Grade: A+");
    }

    // method to display student details
    public void display(){
        System.out.println("Students details are:");
        System.out.println("Roll: " + " " + roll);
        System.out.println("Name: " + " " + name);
        System.out.println("Total Marks: " + " " + totalMarks());
        System.out.println("Percentage: " + " " + percentage());
        System.out.println("Maths: " + " " + marks[0]);
        System.out.println("OOP in Java: " + " " + marks[1]);
        System.out.println("Microprocessor: " + " " + marks[2]);
        System.out.println("Discrete Mathematics: " + " " + marks[3]);
        System.out.println("UIUX: " + " " + marks[4]);   
    }

    public static void main(String[] args){
        int marks[] = {99,89,85,95,89};
        Students s1 = new Students(1,"Rupesh Adhikari",marks);
        s1.display();
        s1.grade();
    }
}
