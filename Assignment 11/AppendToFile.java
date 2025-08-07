import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class AppendToFile {
    public static void main(String[] args) throws IOException{
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the File Name : ");
        String fileName = scanner.nextLine();

        System.out.print("Enter text to append : ");
        String userInput = scanner.nextLine();

        FileWriter writer = new FileWriter(fileName, true);
        writer.write(userInput + "\n");

        System.out.println("Text appended");
        
        scanner.close();
        writer.close();
    }
}
