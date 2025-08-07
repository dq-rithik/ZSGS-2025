import java.util.Scanner;

public class ReturnInTryFinally {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number to square : ");
        int val = scanner.nextInt();

        int result = squareValue(val);

        System.out.println("Returned value: " + result);
        scanner.close();
    }

    public static int squareValue(int val){
        try{
            System.out.println("try block");
            return val * val;
        }
        finally{
            System.out.println("finally block");
        }
    }
}
