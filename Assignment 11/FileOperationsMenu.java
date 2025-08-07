import java.io.*;
import java.util.*;

public class FileOperationsMenu {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== File Operations Menu =====");
            System.out.println("1. Write user content to a file");
            System.out.println("2. Copy content from one file to another");
            System.out.println("3. Modify content of a file");
            System.out.println("4. Search a word in a file and count");
            System.out.println("5. Copy product list from .txt to .csv");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    writeUserInputToFile();
                    break;
                case 2:
                    copyFileToFile();
                    break;
                case 3:
                    modifyFileContent();
                    break;
                case 4:
                    searchWordInFile();
                    break;
                case 5:
                    txtToCsv();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // a) Write user input to a file
    public static void writeUserInputToFile() {
        try {
            System.out.print("Enter destination filename: ");
            String filename = scanner.nextLine();
            FileWriter writer = new FileWriter(filename);

            System.out.println("Enter content (type 'exit' to finish):");
            String line;
            while (!(line = scanner.nextLine()).equalsIgnoreCase("exit")) {
                writer.write(line + "\n");
            }
            writer.close();
            System.out.println("Content written to " + filename);
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }

    // b) Copy content from one file to another
    public static void copyFileToFile() {
        try {
            System.out.print("Enter source filename: ");
            String src = scanner.nextLine();

            System.out.print("Enter destination filename: ");
            String dest = scanner.nextLine();

            Scanner reader = new Scanner(new File(src));
            FileWriter writer = new FileWriter(dest);

            while (reader.hasNextLine()) {
                writer.write(reader.nextLine() + "\n");
            }

            reader.close();
            writer.close();
            System.out.println("Copied content from " + src + " to " + dest);
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }

    // c) Modify content of a file
    public static void modifyFileContent() {
        try {
            System.out.print("Enter filename to modify: ");
            String filename = scanner.nextLine();

            List<String> lines = new ArrayList<>();
            Scanner fileScanner = new Scanner(new File(filename));

            while (fileScanner.hasNextLine()) {
                lines.add(fileScanner.nextLine());
            }

            fileScanner.close();

            System.out.println("Existing content:");
            for (int i = 0; i < lines.size(); i++) {
                System.out.println((i + 1) + ": " + lines.get(i));
            }

            System.out.print("Enter line number to modify: ");
            int lineNum = scanner.nextInt();
            scanner.nextLine();

            if (lineNum < 1 || lineNum > lines.size()) {
                System.out.println("Invalid line number.");
                return;
            }

            System.out.print("Enter new content: ");
            String newContent = scanner.nextLine();

            lines.set(lineNum - 1, newContent);

            FileWriter writer = new FileWriter(filename);
            for (String l : lines) {
                writer.write(l + "\n");
            }

            writer.close();
            System.out.println("File updated.");
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }

    // d) Search a word in a file and count its occurrences
    public static void searchWordInFile() {
        try {
            System.out.print("Enter filename: ");
            String filename = scanner.nextLine();

            System.out.print("Enter word to search: ");
            String word = scanner.nextLine().toLowerCase();

            Scanner reader = new Scanner(new File(filename));
            int count = 0;

            while (reader.hasNextLine()) {
                String[] words = reader.nextLine().toLowerCase().split("\\W+");
                for (String w : words) {
                    if (w.equals(word)) {
                        count++;
                    }
                }
            }

            reader.close();
            System.out.println("The word '" + word + "' appears " + count + " times.");
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }

    // e) Read product list from .txt and write to .csv
    public static void txtToCsv() {
        try {
            System.out.print("Enter .txt source filename: ");
            String txtFile = scanner.nextLine();

            System.out.print("Enter .csv destination filename: ");
            String csvFile = scanner.nextLine();

            Scanner reader = new Scanner(new File(txtFile));
            FileWriter writer = new FileWriter(csvFile);

            while (reader.hasNextLine()) {
                String line = reader.nextLine().trim();
                if (!line.isEmpty()) {
                    writer.write(line.replaceAll("\\s+", ",") + "\n");
                }
            }

            reader.close();
            writer.close();
            System.out.println("Products copied from " + txtFile + " to " + csvFile);
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }
}
