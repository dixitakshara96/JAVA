package Threads;

public class ThreadScheduler {
    
    public static void main(String[] args) {

        Thread t1 = new Thread(
            () -> {
                System.out.println("T1 THread");
            }
        );

        Thread t2 = new Thread(
            () -> {
                System.out.println("T2 THread");
            }
        );

        t1.setPriority(3);
        t2.setPriority(9);

        System.out.println(t1.getPriority());
        System.out.println(t2.getPriority());

        
        t1.start();
        t2.start();

    }
    
}
