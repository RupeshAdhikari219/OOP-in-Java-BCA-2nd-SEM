        /* NullPointerException */
package Unit_5;

public class NPE {
    public static void main(String[] args) {
        
        String str = null;
        try 
        {
        System.out.println(str.toUpperCase());
        }
        catch(NullPointerException n)
        {
            
        }
    }

}
