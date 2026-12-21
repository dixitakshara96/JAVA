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
        
        System.out.println(t1.isAlive());

        t1.start();
         System.out.println(t1.isAlive());
        // this is used because hum chahte hai ki pehle thread t1 ka execution hi start ho aur pura complete ho uske baad hi aage kuch ho 
        // It makes the calling thread wait until the thread on which join() is called terminates.
        t1.join();

        System.out.println(t1.isAlive());

        System.out.println("Thread using lambda ");
    }
    
}
