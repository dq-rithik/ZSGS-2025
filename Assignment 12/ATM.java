import java.util.Scanner;

public class ATM{
    static int balance=1000;
    static Scanner scanner = new Scanner(System.in);
    static int amt = 0;
    public static void main(String[] args){
        
        Thread pinCheck = new Thread(()->{
            
            System.out.print("Enter Your Pin Number : ");
            int userPin = scanner.nextInt();
            int pin = 1234;
            
            if(userPin == pin){
                System.out.println("PIN Verified");
            }
            else{
                System.out.println("You Entered Wrong Pin");
                System.exit(0);
            }
            
        });

        Thread withdraw=new Thread(()->{
            System.out.print("Enter the amount to be withdrawn : ");
            amt = scanner.nextInt();

            if(balance >= amt){
                balance -= amt;
                System.out.println("Withdrawn: " + amt);
                //System.out.println("Balance Amount : " + balance);
            }
            else{
                System.out.println("Insufficient Balance");
            }
        });
        

        Thread checkBalance = new Thread(()->{
            System.out.println("Current Balance : " + balance);
        });

        Thread receipt = new Thread(()->{
            System.out.println("Printing Receipt");
            System.out.printf(
                """
                Amount before Withdrawn : %d
                Debited Amount : %d      

                """,balance + amt ,amt);
        });

        pinCheck.start();
        try{
            pinCheck.join();
        }
        catch(Exception e){

        }
        withdraw.start();
        try{
            withdraw.join();
        }
        catch(Exception e){

        }
        checkBalance.start();
        try{
            checkBalance.join();
        }
        catch(Exception e){

        }
        receipt.start();
    }
}
