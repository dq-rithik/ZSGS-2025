import java.util.InputMismatchException;
import java.util.Scanner;

public class Exception2{
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a Value 1: ");
        String value1 = scanner.nextLine();

        System.out.print("Enter a Value 2: ");
        String value2 = scanner.nextLine();
        
        try{
            int quotient = Integer.parseInt(value1) / Integer.parseInt(value2);
            System.out.println("Quotient : " + quotient);
        }
        catch(InputMismatchException e){
            System.out.println("Input mismatch");
        }
        catch(NumberFormatException e){
            System.out.println("Your value is not a number "+ e.getMessage());
        }
        catch(ArithmeticException e){
            System.out.println("Second value is never be Zero");
        }
        catch(Exception e){
            System.out.println("General Error: " + e.getMessage());
        }

        scanner.close();
    }

}
