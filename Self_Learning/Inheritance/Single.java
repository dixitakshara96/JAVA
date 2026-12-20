package Inheritance;

class Parent {

    Parent(){
        System.out.println("Implicit super ka kamaal");
    }

    void display() {
        System.out.println("Parent class aka SuperClass");
    }
}

class Child extends Parent {

    Child() {
        System.out.println("Implicit this ka jaadu");
    }

    void show(){
        // dekha output pehle super() run hoga then this() implicitly 😮 jab manually kuch nhi likh rhe super() ya this()
        System.out.println("Child class aka SubClass");
    }
}

public class Single {
    
    public static void main(String[] args) {

        Child c = new Child();
        c.show();
        c.display();
    }

}
