package Exceptions;

public class MethodThrows {

    public static void display() throws ArithmeticException {

        int a = 5;
        int b = 0;
        System.out.println(a/b);
    }

    public static void main(String[] args) {

        try{

            display();

        }catch(ArithmeticException e) {
            System.out.println(e.getMessage() + "\n");
            System.out.println(e.toString() + "\n");
            System.out.println(e.getStackTrace() + "\n");
            e.printStackTrace();
        }
    }
    
}
