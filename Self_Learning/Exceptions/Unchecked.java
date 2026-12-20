package Exceptions;

public class Unchecked {

    public static void main(String[] args) {

        try {

            int a = 5; 
            int b = 0;

            System.out.println(a/b);
            System.out.println("just divided integer by 0");
        }catch(ArithmeticException e) {
            System.out.println(e.getMessage() + "\n");
            System.out.println(e.getStackTrace() + "\n");
            e.printStackTrace();
        }

        System.out.println("\nException handled successfully !");
    }
    
}
