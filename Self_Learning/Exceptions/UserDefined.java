package Exceptions;

import java.util.Scanner;


class Payment extends Exception {
    
    Payment(String message){
        super(message);
    }
}

public class UserDefined {
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter amount: ");
        int amount = sc.nextInt();
        
        try {
            if (amount < 200) throw new Payment("Low Account Balance ! ");
            
        }catch(Payment e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Your Account Balance is Sufficient !");
    }
}
