import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class ReadFile{
    public static void main(String[] args) throws FileNotFoundException {
        
        String filePath = new java.util.Scanner(System.in).nextLine();

        File file = new File(filePath);
        Scanner reader = new Scanner(file);
        
        while(reader.hasNextLine()){
            System.out.println(reader.nextLine());
        }

        reader.close();
    }
}
