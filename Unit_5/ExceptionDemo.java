/*
    Explain the purpose of the try, catch, throw, throws, and finally keywords in Java with a suitable example.
*/
package Unit_5;

public class ExceptionDemo {
    void checkAge(int age) throws Exception{
        if(age<18){
            throw new Exception("Not eligible for voting");
        }
        else{
            System.out.println("Eligible for voting");
        }
    }
public static void main(String[] args) {
    ExceptionDemo obj = new ExceptionDemo();

    try{
        obj.checkAge(15);
    }
    catch(Exception e){
        System.out.println(e.getMessage());
    }
    finally{
        System.out.println("Program Completed");
    }
}

}
