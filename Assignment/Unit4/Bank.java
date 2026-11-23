package Assignment.Unit4;

public class Bank {
    void interestRate()
    {
        int rate = 5;
        System.out.println(rate + "%");
    }
}
class NabilBank extends Bank {
    @Override 
    void interestRate()
    {
        int rate = 8;
        System.out.println(rate + "%");
    }
}
class Demo {
    public static void main(String[] args){
        Bank nb = new NabilBank();
        nb.interestRate();
    }
}