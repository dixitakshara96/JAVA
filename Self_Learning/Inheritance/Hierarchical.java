package Inheritance;

class Animal {

    void display(){
        System.out.println("I am a animal");
    }
}

class Dog extends Animal {

    void sound() {
        System.out.println("I am a dog barks !");
    }
}

class Cat extends Animal {

    void sound() {
        System.out.println("I am a cat meow !");
    }
}

public class Hierarchical {
    
    public static void main(String[] args){

        Cat c = new Cat();

        Dog d = new Dog();

        c.display();
        c.sound();
        d.display();
        d.sound();
    }
}
