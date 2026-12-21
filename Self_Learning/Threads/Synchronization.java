package Threads;

class MyThread implements Runnable{

    int count = 0 ;

    public void increment() {
        count++;
    }

    synchronized public void run(){

        for (int i = 0 ; i < 10000; i++) {
            this.increment();
        }
    }
}

public class Synchronization {

    public static void main(String[] args) throws InterruptedException {

        MyThread obj1 = new MyThread();
        Thread t1 = new Thread(obj1);

        MyThread obj2= new MyThread();
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(obj1.count );

    }
}
