package String;

public class StrConversion {

    // converts number string to int and Integer

    String str = "123";

    int a = Integer.parseInt(str);

    Integer b = Integer.valueOf(str);

    public static void main(String[] args) {
        StrConversion conversion = new StrConversion();
        System.out.println(conversion.a);

        Integer x = conversion.b;

        System.out.println(String.valueOf(x));
        System.out.println(x.toString());
    }
    
}
