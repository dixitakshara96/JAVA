package Threads;


public class JoinThread {

    public static void main(String[] args) throws InterruptedException{

        Thread t1 = new Thread (
            () -> {
                for (int i = 0 ; i < 3; i++) {
                    System.out.println(i);
                }
            }
        );

        t1.start();
        // this is used because hum chahte hai ki pehle thread t1 ka execution hi start ho aur pura complete ho uske baad hi aage kuch ho 
        t1.join();

        System.out.println("Thread using lambda ");
    }
    
}
