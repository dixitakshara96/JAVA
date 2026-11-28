// Yeh package batata hai ki yeh class Self_Learning ke Threads package ke andar hai.
package Self_Learning.Threads;

// Counter class shared counter ki value ko store aur update karne ke liye banayi gayi hai.
class Counter {

    // Yeh variable jitni baar increment hoga, uska total count store karega.
    int count = 0;

    // synchronized keyword ensure karta hai ki ek time par sirf ek thread is method ko execute kare.
    synchronized void increment() {
        // Counter ki current value ko ek se increase kiya ja raha hai.
        count++;
    }
}

// Main class jahan se program ka execution start hoga.
public class Synchronized {

    // main method Java program ka entry point hota hai.
    public static void main(String[] args)
            // join method ki wajah se aane wale InterruptedException ko handle karne ke liye throws use kiya gaya hai.
            throws InterruptedException {

        // Counter ka ek object banaya gaya hai jise dono threads share karenge.
        Counter c = new Counter();

        // Pehla thread create kiya ja raha hai.
        Thread t1 = new Thread(() -> {  
            // Pehla thread increment operation ko 1000 baar perform karega.
            for (int i = 0; i < 1000; i++)
                // Shared counter ko thread-safe tareeke se increment kiya ja raha hai.
                c.increment();
        });

        // Doosra thread create kiya ja raha hai.
        Thread t2 = new Thread(() -> {
            // Doosra thread bhi increment operation ko 1000 baar perform karega.
            for (int i = 0; i < 1000; i++)
                // Wahi shared counter doosre thread ke through increment kiya ja raha hai.
                c.increment();
        });

        // Pehle thread ko start kiya ja raha hai.
        t1.start();
        // Doosre thread ko start kiya ja raha hai.
        t2.start();

        // Main method thread pehle thread ke complete hone ka wait karega.
        t1.join();
        // Main method thread doosre thread ke complete hone ka wait karega.
        t2.join();

        // Dono threads ke complete hone ke baad final counter value print ki ja rahi hai.
        System.out.println(c.count);
    }
}

// DeadLock 
// iska concept yeh hai ki 2 or more threads ki aapas mai resource dependency hai 
// toh kya ho rha hai ek thread ek resourse ko hold (lock) kiya hua hai and at the same time is waiting for different resource which is hold by differernt thread 
// Mutually exclusive, Hold and Wait, Circular Chain, no Preexemptiom (cheen nhi skte resource aap )
// ab execute hi nhi hoga
    

