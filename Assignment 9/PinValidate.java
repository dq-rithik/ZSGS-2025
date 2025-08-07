import java.util.*;

public class PinValidate{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        try{
            System.out.print("Enter Your ATM Pin : ");
            int pin = scanner.nextInt();

            boolean isValid = validate(pin);

            String str = isValid ? "Pin number is Valid" : "Pin Number is Invalid";

            System.out.println(str);
        }
        catch(InputMismatchException e){
            System.out.println("Invalid input! Please enter numeric digits only.");
        }

        scanner.close();
    }

    public static boolean validate(int pin){
        try{
            if(!(pin >= 1000 && pin <= 9999)){
                return false;
            }
        }
        catch(NumberFormatException e){
            System.out.println("Invalid Pin");
        }

        return true;
    }
}
