class Threads extends Thread{

    @Override
    public void run(){
        for(int i = 1; i <= 5; i++){
            System.out.println(this.getName() + ": Message " + i);
            try{
                sleep(500);
            }
            catch(InterruptedException e){
                System.out.println("Thread interrupted");
            }
        }
        System.out.println(Thread.currentThread());
    }
}

public class MyThread{
    public static void main(String[] args){
        Threads thread1 = new Threads();
        Threads thread2 = new Threads();

        thread1.setName("thread-1");
        thread1.start();

        thread2.setName("thread-2");
        thread2.start();
    }
}
