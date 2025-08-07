public class TaskRunner implements Runnable{

    public void run(){
        for(int i = 1; i <= 10; i++){
            System.out.println(Thread.currentThread().getName() + "" + i);
            try{
                Thread.sleep(1000);
            }
            catch(InterruptedException e){
                System.out.println("Thread Interrupted");
            }
        }
    }

    public static void main(String[] args){
        TaskRunner task1 = new TaskRunner();
        TaskRunner task2 = new TaskRunner();

        Thread thread1 = new Thread(task1, "task-1");
        Thread thread2 = new Thread(task2, "task-2");

        thread1.start();
        thread2.start();
    }
}
