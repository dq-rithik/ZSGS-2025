import java.util.Scanner;

public class StringToIntegerParser {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a Value : ");
        String input = scanner.nextLine();

        try{
            int number = parseStringToInt(input);
            System.out.println("Parsed number: " + number);
        }
        catch(NumberFormatException e){
            System.out.println("Error: '" + input + "' is not a valid number.");
        }

        scanner.close();
    }

    public static int parseStringToInt(String input) throws NumberFormatException{
        return Integer.parseInt(input);
    }
}
