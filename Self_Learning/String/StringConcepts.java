package String;

public class StringConcepts {
    
    public static void main(String[] args){

        String str1 = "ABCD"; // created in String Pool
        String str2 = "ABCD"; // referencing to same object ini string pool

        String str3 = new String("ABCD"); // created object in heap 
        String str4 = new String("ABCD"); // created object again (not using same) in heap 

        System.out.println(str1.equals(str2)); // .equals() checks the content
        System.out.println(str1.equals(str3));

        System.out.println( str1 == str2 ); // == checks memory reference
        System.out.println( str3 == str4);
        System.out.println( str2 == str4);

        String name = "abcd";

        System.out.println(str1 == name); // memory reference
        System.out.println(str1.equals(name)); // checks content case-sensitive
        System.out.println(str1.equalsIgnoreCase(name)); // checks content not case-sensitive
        System.out.println(str1.compareTo(name)); // checks ASCII or lexicographical values



    }
}
