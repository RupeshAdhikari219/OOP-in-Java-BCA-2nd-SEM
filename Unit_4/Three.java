package Unit_4;

interface One {
    void print1();
}
interface Two extends One {
    void print2();
    }

public class Three implements Two {
    void print1()
    {
        System.out.println("Interface One");
    }
    void print2()
    {
        System.out.println("Interface Two");
    }
    public static void main(String[] args) {
        Three r = new Three();
        r.print1();
        r.print2();
    }
}
