package Unit_6;

// Q. Write a Java program to write data into a file using the FileWriter class.

import java.io.*;

public class fileWriter {
    public static void main(String[] args) {
        try {
            FileWriter f = new FileWriter("Example.txt");

            try {
                f.write("Java programming is my subject");
            }
            finally {
                f.close();
            }
            System.out.println("Succesfully Data wrote in a file");
        }
        catch (IOException e) {
            System.out.println(e);
        }
    }
}