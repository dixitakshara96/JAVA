package String;

import java.util.Arrays;

public class StrToChar {
    
    public static void main(String[] args) {

        String str = "abcdefgh";

        char[] arr = new char[4];

        char ch = str.charAt(4);

        char[] arr2 = str.toCharArray();

        str.getChars(2, 6, arr, 0);

        System.out.println("\nConverting String substring into char array\n " + Arrays.toString(arr));

        System.out.println("\nAccessing each String element as type char: " + ch);

        System.out.println("\nConversion of String to char array: \n" + Arrays.toString(arr2));
    }
}
