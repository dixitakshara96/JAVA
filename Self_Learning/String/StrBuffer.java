package String;

public class StrBuffer {

    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer("Akshara");

        String str = String.valueOf(sb);

        sb.append(" Dixit");

        System.out.println(sb.length());
        System.out.println(sb.capacity());
        System.out.println(sb.reverse());
        System.out.println(sb);

        
        // sb.setCharAt(8, ' ');

        sb.reverse();
        System.out.println(sb);

        sb.insert(7, "r");
        System.out.println(sb);

        sb.delete(7,8);
        System.out.println(sb);

        // sb.setLength()
        System.out.println(str);
    }
    
}
