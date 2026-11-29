package Unit_5;

// Q. Write a Java program to demonstrate user-defined exception handling using a custom InvalidAgeException.

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

public class VotingDemo {

    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("\nNot eligible for voting");
        }
        else {
            System.out.println("Eligible for voting");
        }
    }

    public static void main(String[] args) {
        try {
            checkAge(16);
        }
        catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}