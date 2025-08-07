public class OddEven{
    int num = 1;
    int end = 20;

    public synchronized void odd(){
        while(num <= end) {
            if(num % 2 == 1){
                System.out.print(num + " ");
                num++;
                try {
                    Thread.sleep(1000);
                }
                catch (InterruptedException e){
                }
                notify();
            }
            else{
                try{
                    wait();
                }
                catch(InterruptedException e){
                    System.out.println("Thread Interrupted");
                }
            }
        }
    }
    public synchronized void even(){
        while(num <= end) {
            if(num % 2 == 0){
                System.out.print(num + " ");
                num++;
                try{
                    Thread.sleep(1000);
                }
                catch(InterruptedException e){
                }
                notify();
            }
            else{
                try {
                    wait();
                } catch (InterruptedException e) {
                    System.out.println("Thread Interrupted");
                }
            }
        }
    }
    public static void main(String[] args) {
        OddEven oddeven = new OddEven();

        Thread thread1 = new Thread(() -> oddeven.odd());
        Thread thread2 = new Thread(() -> oddeven.even());

        thread1.start();
        thread2.start();

    }
}
