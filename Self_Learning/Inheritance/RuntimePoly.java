package Inheritance;

class Animal {

    void sound(){
        System.out.println("I am a animal sound !");
    }
}

class Dog extends Animal {

    void sound() {
        System.out.println("I am a dog barks !");
    }
}

public class RuntimePoly {
    
    public static void main(String[] args){

        Animal d = new Dog();
        // this is called Dynamic Method Dispatch 
        // jiska actual object type uska method runtime pe run hoga 
        // here Animal is the reference type
        // Dog is the actual object type
        d.sound();
    }
}
