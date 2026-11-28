package Self_Learning.FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class FileWrite {

    public static void main(String[] args) {

        try {
            FileWriter fw = new FileWriter("student.txt");

            fw.write("Hello Java!");
            fw.write("\nLearning File Handling");

            fw.close();

            System.out.println("Data written successfully");

        } catch (IOException e) {
            System.out.println(e);
        }
    }
    
}
