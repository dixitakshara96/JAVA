package Inheritance;


class A {

    A(){
        System.out.println("Parent Constructor invokes automatically");
    }
}

class B extends A {
    String name;
    B() {
        System.out.println("Child Constructor invokes auomatically");
    }

    B(String name) {
        this();
        this.name = name;
    }

    void display(){
        System.out.println("Name: " + name);
    }
}


public class ConstructorChaining {
    public static void main(String[] args){

        B b = new B("Shyam");
        b.display();
    }
}
