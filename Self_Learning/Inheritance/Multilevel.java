package Inheritance;


class Animal {

    void display(){
        System.out.println("I am a Animal");
    }
}

class Dog extends Animal{

    void show() {
        System.out.println("I am a Dog");
    }
}

class GermanShepherd extends Dog {

    void breed() {
        System.out.println("I am a German Shepherd");
    }
}

public class Multilevel {
    
    public static void main(String[] args) {

        GermanShepherd gs = new GermanShepherd();

        gs.breed();
        gs.display();
        gs.show();
    }
}
