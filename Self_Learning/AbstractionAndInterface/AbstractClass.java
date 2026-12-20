package AbstractionAndInterface;

abstract class Person{

    String name;

    Person(String name){
        this.name = name;
    }

    void display() {
        System.out.println("Name: " + this.name);
    }

    abstract void work();

}


class Student extends Person{

    Student(String name) {
        super(name);
    }

    void work() {
        System.out.println("Student is Studying");
    }

    void detail(){
        System.out.println("B.TECH");
    }
}

public class AbstractClass {

    public static void main(String[] args) {

        Student stud = new Student("Mohan");

        stud.display();
        stud.work();
        stud.detail();

        // absract class can reference but not be used to create object type
        Person p = new Student("Radha");
        p.display();
        p.work();
        // p.detail(); error because detail() method ka absract class se koi matlab nhi hai 
        // aur p humara abstract class ka reference hi hai toh not possible
    }
    
}
