package Unit_3;

public class BankAccount {
    // Encapsulation: private fields
    private int accountNumber;
    private String holderName;
    private double balance;

    // Constructor
    BankAccount(int accountNumber, String holderName, double balance){
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Deposit Method
    public void deposit(double amount){
        if(amount>0){
            balance = balance + amount;
            System.out.println("Amount deposited Succesfully. New Balance is : " + " " + balance);
        }
        else
            System.out.println("Invalid Request");
    }
    // Withdraw Method
    public void withdraw(double amount){
        if(amount>0 && amount<=balance){
            balance=balance-amount;
            System.out.println("Amount Withdraw succesfully. New Balance is :" + " " + balance);
        }
        else
            System.out.println("Insufficient Balance or Invalid Request");
    }
    // Display Method
    public void display(){
        System.out.println("Account Number: " + " " + accountNumber);
        System.out.println("Account Holder Name: " + " " + holderName);
        System.out.println("Account Balance: " + " " + balance);
    }

    public static void main(String[] args){
        BankAccount b1 = new BankAccount(101,"Rupesh Adhikari",60000);
        b1.display();
        b1.deposit(15000);
        b1.withdraw(70000);
        b1.display();
    }
}
