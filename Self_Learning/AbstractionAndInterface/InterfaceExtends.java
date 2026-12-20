package AbstractionAndInterface;

interface Payment{
    void pay();
}

class UPI implements Payment{

    // this will through error because implicitly methods in interfaces are Public + Abstract 
    // void pay(){
    //     System.out.println("Paid using UPI");
    // }
    // needs to write public
    public void pay(){
        System.out.println("Paid using UPI");
    }

}

public class InterfaceExtends {
    
    public static void main(String[] args) {

        Payment p = new UPI();
        p.pay();

        
    }

}
