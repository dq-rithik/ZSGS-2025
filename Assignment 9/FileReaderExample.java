import java.io.*;

public class FileReaderExample {

    public static void main(String[] args) {
        readFile("sample.txt");
    }

    public static void readFile(String fileName) {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(fileName));
            String line;
            while((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch(FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch(IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        } finally {
            try {
                if(reader != null) {
                    reader.close();
                }
            } catch(IOException e) {
                System.out.println("Error closing file: " + e.getMessage());
            }
        }
    }
}
