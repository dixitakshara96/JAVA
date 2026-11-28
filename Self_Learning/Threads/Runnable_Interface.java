package Self_Learning.Threads;

// implemented Runnable interface
class MyThread implements Runnable{

    // defined run() method
    public void run() {
        System.out.println("Created Thread using Runnable Interface");
    }
}


public class Runnable_Interface {

    public static void main(String[] args) {

        // created object of MyThread
        MyThread task = new MyThread();

        // thread create thodi hua hai 
        // task.start();

        // created Thread of task object
        Thread t1 = new Thread(task);
        t1.start();

    }
    
}
