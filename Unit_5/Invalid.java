package Unit_5;

// Write a Java program to demonstrate the use of throw and throws keywords for a method that validates user input.

public class Invalid {
    static void validate(int age) throws Exception{
        if(age<18){
            throw new Exception("Invalid Age");
        }
        else{
            System.out.println("Valid Age");
        }
    }
    public static void main(String[] args) {
        try{
            validate(12);
        }
        catch (Exception e){
            System.out.println("Exception Occurs:" + " " + e.getMessage());
        }
        finally {
            System.out.println("End of program");
        }
    }
}
