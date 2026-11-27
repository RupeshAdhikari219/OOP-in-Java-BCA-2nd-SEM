/* 
    Write a Java program to demonstrate the use of `extends` and
    `super` keywords, constructor chaining, and method overriding 
    in inheritance.
*/
package Unit_4;

class TV {
    String ChannleName;
    int ChannleNumber;

    TV(String ChannleName, int ChannleNumber)
    {
        this.ChannleName = ChannleName;
        this.ChannleNumber = ChannleNumber;
        System.out.println("");
    }
    void type()
    {
        System.out.println("Channle Name: " + " " + ChannleName );
        System.out.println("The channle Number: " + ChannleNumber);
    }
}
class Remote extends TV {
    String RemoteType;

    Remote(){
        super("Nick",800);

        RemoteType = "Smart Remote";

        System.out.println("Remote Constructor Called");
    }

    @Override 
    void type()
    {
        System.out.println("Remote Type: "+ RemoteType);

        // Accessing super class variable
        System.out.println("Channle Name: " + super.ChannleName);

        // Calling Superclass Method
        super.type();
    }
}

public class SuperKeywordDemo {
    public static void main(String[] args) {
        Remote r = new Remote();
        r.type();
    }    
}