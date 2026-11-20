// Design a class student with roll number, name, and marks of 6 subject.
// Write methods to calculate total, percentage, division/grade
// and display a detailed marksheet using constructor and method calls.
package Unit_3;
public class StudentDetails {
    int roll;
    String name;
    int marks[] = new int[6];

    StudentDetails(int roll, String name, int marks[]){
        this.roll=roll;
        this.name=name;
        for(int i=0;i<6;i++){
            this.marks[i]=marks[i];
        }
    }
    // total marks
    int Total(){
        int total=0;
        for(int i=0;i<6;i++){
            total=total+marks[i];
        }
        return total;
    }
    double Percentage(){
        double per=(Total())/6.0;
        return per;
    }
    void Division(){
        double per=Percentage();
        if(per<40){
            System.out.println("Division: Fail");
        }
        else if(per<60){
            System.out.println("Division: Third Division");
        }
        else if(per<80){
            System.out.println("Division: Second Division");
        }
        else if(per<90){
            System.out.println("Division: First Division");
        }
        else{
            System.out.println("Division: Distinction");
        }   
    }
    void display(){
        System.out.println("Roll: " + " " + roll);
        System.out.println("Name: " + " " + name);
        System.out.println("subject 1:" + " " + marks[0]);
        System.out.println("subject 2:" + " " + marks[1]);
        System.out.println("subject 3:" + " " + marks[2]);
        System.out.println("subject 4:" + " " + marks[3]);
        System.out.println("subject 5:" + " " + marks[4]);
        System.out.println("subject 6:" + " " + marks[5]);
        System.out.println("Total Marks: " + " " + Total());
        System.out.println("Percentage: " + " " + Percentage());
    }
    public static void main(String[] args){
        int marks[] = {90,87,96,89,93,89};
        StudentDetails s1 = new StudentDetails(1,"Rupesh Adhikari",marks);
        s1.display();
        s1.Division();
    }
}
