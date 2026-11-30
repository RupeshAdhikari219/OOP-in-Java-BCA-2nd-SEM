package Unit_6;

// Write a Java program to create a file using the File class

import java.io.File;
import java.io.IOException;
class CreateFile {
    public static void main(String[] args) {
        try{
            File myFile = new File("Example.txt");

            if(myFile.createNewFile()){
                System.out.println("File Created Successfully");
            }
            else {
                System.out.println("File already Exist");
            }
        }
        catch (IOException e){
            System.out.println("An error occured");
        }
    }
}