package Unit_6;

// Q. Write a Java program to copy the contents of one file to another using byte streams.

import java.io.*;

class CopyFile {
    public static void main(String[] args) {
        try {
            FileInputStream fis = new FileInputStream("Example.txt");
            FileOutputStream fos = new FileOutputStream("Destination.txt");

            int data;

            while ((data = fis.read()) != -1) {
                fos.write(data);
            }

            fis.close();
            fos.close();

            System.out.println("File Copied Successfully");
        }
        catch (IOException e) {
            System.out.println("An Error occured");
        }
    }
}