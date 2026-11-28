package Self_Learning.FileHandling;

import java.io.File;
import java.io.IOException;

public class FileCLass {

    public static void main(String[] args)
            throws IOException {

        File file = new File("students.txt");

        if (file.createNewFile()) {
            System.out.println("File created");
        } else {
            System.out.println("File already exists");
        }

        System.out.println(file.getName());
        System.out.println(file.exists());
        System.out.println(file.length());
        System.out.println(file.getAbsolutePath());
    }
}

