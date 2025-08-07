import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class WordsCount{

    public static void main(String[] args) throws FileNotFoundException {
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the filename : ");
        String filename = scanner.nextLine();

        File file = new File(filename);
        Scanner reader = new Scanner(file);

        int lines = 0;
        int wordsCount = 0;
        int characterCount = 0;

        while(reader.hasNextLine()){
            String line = reader.nextLine();

            String[] words = line.split("\\s+");
            wordsCount += words.length;

            for(String str : words){
                characterCount += str.length();
            }

            lines++;
        }

        System.out.println("Number of Lines : " + lines);
        System.out.println("Number of Words : " + wordsCount);
        System.out.println("Number of Characters : " + characterCount);

        reader.close();
        scanner.close();
    }
}
