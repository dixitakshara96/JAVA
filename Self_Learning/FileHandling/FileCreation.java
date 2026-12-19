package FileHandling;

import java.io.*;


public class FileCreation {
    
    public static void main(String[] args) {

        File f = new File("data.txt");

        try {

            if (f.createNewFile()) {
                System.out.println("File created !");
            }

            else {
                System.out.println("File already Exist !");
            }
        }

        catch(IOException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("File name: " + f.getName());
        System.out.println("File path: " + f.getPath());
        System.out.println("Absolute File path: " + f.getAbsolutePath());
    }
}
