package FileHandling;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class ByteInputStream {
      
    public static void main(String[] args) {

        try {
        FileInputStream fin = new FileInputStream("data.txt");

            int ch;

            while( ( ch = fin.read() ) != -1) {
                System.out.println((char) ch );
            }
            fin.close();

        }catch(IOException e) {
            System.out.println(e.getMessage());
        }
    }
    
}
