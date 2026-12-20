package Inheritance;


class Parent {

    Parent(){

        // 3rd phir yaha aayega aur this() se milega
        this("Hello !");
        System.out.println("Explicit super ka kamaal");
    }

    Parent(String s){

        // ab yaha aayega at last 
        System.out.println("Explicit parameterized super ka kamaal " + s);
    }

    
}

class Child extends Parent {

    Child() {

        // 1st sabse pehle yaha aayenge aur explicit this() se milega
        this("Hey !");
        System.out.println("object create hui tabh mai class hua");
    }

    Child(String str) {
        // 2nd yaha aayega aur Implicit super() se milega
        System.out.println("explicit this() se mai call hua " + str);
    }

}

public class SuperKeyword {
    
    public static void main(String[] args) {

        Child c = new Child();
    }
}
