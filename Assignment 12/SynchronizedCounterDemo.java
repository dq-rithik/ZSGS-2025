class Counter{
    int count = 0;
}

class Worker extends Thread{
    Counter counter;

    public Worker(Counter counter){
        this.counter = counter;
    }

    @Override
    public void run(){
        for(int i = 1; i <= 1000; i++){
            counter.count++;
        }
    }
}

public class SynchronizedCounterDemo{
    public static void main(String[] args){
        Counter counter = new Counter();

        Thread t1 = new Worker(counter);
        Thread t2 = new Worker(counter);
        Thread t3 = new Worker(counter);

        t1.start();
        t2.start();
        t3.start();

        try{
            t1.join();
            t2.join();
            t3.join();
        }
        catch(InterruptedException e){
            System.out.println("Interrupted");
        }

        System.out.println("Final Counter Value: " + counter.count);
    }
}
