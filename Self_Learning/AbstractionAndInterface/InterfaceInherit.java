package AbstractionAndInterface;

interface Vehicle {
    void speed();
}

interface Car {
    void brand();
}

interface Mercedes extends Vehicle, Car {
    
    void model();
}

class Transport implements Mercedes {

    public void model() {
        System.out.println("BEKT23");
    } 

    public void speed() {
        System.out.println("50km/h");
    } 
    public void brand() {
        System.out.println("Mercedes");
    } 

    void display(){
        System.out.println("Vehicle: Car\nBrand: Mercedes\nModel: BEKT23");
    }
}

public class InterfaceInherit {
    
    public static void main(String[] args) {
        Mercedes md = new Transport();
        md.model();
        md.speed();
        md.brand();
        // md.display();

        Transport tr = new Transport();
        System.out.println();
        tr.display();
    }

}
