
package Unit_6;

// Write a Java program to delete a file using the File class

import java.io.File;

class DeleteFile {
    public static void main(String[] args) {

        File myFile = new File("Example.txt");

        if (myFile.delete()) {
            System.out.println("File Deleted Successfully");
        }
        else {
            System.out.println("Failed to Delete the File");
        }
    }
}
