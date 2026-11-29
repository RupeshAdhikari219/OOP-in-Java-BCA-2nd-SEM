package Unit_5;

// Q. Write a Java program to demonstrate user-defined exception handling using InvalidMarksException.

class InvalidMarksException extends Exception {
    InvalidMarksException(String msg) {
        super(msg);
    }
}

public class MarksDemo {
    static void checkMarks(int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("\nEntered Marks is Invalid.");
        }
        else {
            System.out.println("Your Marks is " + " " + marks);
        }
    }

    public static void main(String[] args) {
        try {
            checkMarks(120);
        }
        catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("End of Program");
        }
    }
}