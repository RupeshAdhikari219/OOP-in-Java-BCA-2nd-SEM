/* create a class bank with private members: accountNumber, name, balance.
   Implement:
   1. Default and parameterized constructors.
   2. Methods to deposit, withdraw and balance inquiry.
   3. Validation for insufficient balance.
   4. Demonstrate object creation and method innvocation.
*/
package Assignment.Unit3;

public class Bank {
    private int accountNumber;
    private String name;
    private double balance;

    // Default constructor
    public Bank(){
        accountNumber = 101;
        name = "Ramesh Khatiwadaa";
        balance = 1500000;
    }

    // Parameterized constructor
    public Bank(int accountNumber, String name, double balance){
        this.accountNumber = accountNumber;
        this.name = name;       
        this.balance = balance;
    }

    // Deposit Method
    public void deposite(double amount){
        if(amount>0){
            balance = balance + amount;
            System.out.println("Rs. " + amount + " deposited Succesfully");
        }
        else
            System.out.println("Invalid Amount");
    }

    // Withdraw Method
    public void withdraw(double amount){
        if(amount<=0){
            System.out.println("Invalid Amount");
        }
        else if(amount>balance){
            System.out.println("Insufficient Balance");
        }
        else{
            balance = balance - amount;
            System.out.println("Rs." + amount + " withdrawn Succesfully");
        }
    }

    // Balance Inquiry Method
    public void balanceInquiry(){
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Name: " + name);
        System.out.println("Balance: Rs. " + balance);
    }

    public static void main(String[] args){

        // Creating an object using default constructor
        Bank b1 = new Bank();
        b1.balanceInquiry();


        // Creating an object using parameterized constructor
        Bank b2 = new Bank(219, "Ram Khatiwada", 500000);
        b2.balanceInquiry();

        // Withdrawing money
        b2.withdraw(10000);
        b2.balanceInquiry();

        // Depositing money
        b2.deposite(15000);
        b2.balanceInquiry();
    }
}
 