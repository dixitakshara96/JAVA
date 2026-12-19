package String;

public class ImmutableStr {
    
    public static void main(String[] args) {

        String name = "ABCD EFGH";

        // change the reference not the String "ABCD" so it will work without any errors
        // name = "pqrs";

        // this will through error as string is immutable
        // name.charAt(3) = 'e'

        System.out.println(name);

        String name2 = "XYZ";

        System.out.println("---STRING OPERATION---");
        System.out.println(name.concat(name2));
        System.out.println(name.substring(0));
        System.out.println(name.substring(2,6));
        System.out.println(name.length());
        System.out.println(name.startsWith("A"));
        System.out.println(name.endsWith("D"));
        System.out.println(name.contains("C"));
        System.out.println(name.toLowerCase());
        System.out.println(name.trim());
        System.out.println(name.equals("ABCD EFGH"));
        System.out.println(name.equalsIgnoreCase("abcd efgh"));

        System.out.println("\nThis shows that String operation don't change strings they create new string objects as Strings are immutable");
        System.out.println(name + "\n" + name2);

        
    }
}
