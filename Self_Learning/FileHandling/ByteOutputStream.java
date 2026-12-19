package FileHandling;

import java.io.FileOutputStream;
import java.io.IOException;

public class ByteOutputStream {
    
    public static void main(String[] args) {

        try{

            FileOutputStream fout = new FileOutputStream("data.txt");
            String name = "Akshara Dixit";
            String course = "Btech";

            fout.write(name.getBytes());
            fout.write(course.getBytes());
            System.out.println("Write file successfully ! ");
            fout.close();

        } catch(IOException e) {

            System.out.println(e.getMessage());
        }
    }
}
