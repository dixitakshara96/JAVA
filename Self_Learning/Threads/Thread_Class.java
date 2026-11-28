package Self_Learning.Threads;

// Thread class ko extend kar rhe hai Inherit
class MyThread extends Thread{

    // run() method ko override kar rhe hai 
    public void run(){
        System.out.println("Created Thread Using Thread class");
    }
}

public class Thread_Class {
    
    public static void main(String[] args){

        // we have created a thread t1 
        MyThread t1 = new MyThread();

        // started a thread and also run() executes it
        // we can`t write run() and start a thread execution
        t1.start();
    }

}
