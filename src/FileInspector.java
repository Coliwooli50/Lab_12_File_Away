import javax.swing.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileInspector {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        // Set the default directory to the 'src' folder of the project
        Path currentRelativePath = Paths.get("");
        String s = currentRelativePath.toAbsolutePath().toString();
        chooser.setCurrentDirectory(new File(s + "\\src"));

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            processFile(selectedFile);
        } else {
            System.out.println("File selection cancelled by the user.");
        }
    }

    private static void processFile(File file) {
        String fileName = file.getName();
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;
        String line;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            System.out.println("Reading file: " + fileName);
            System.out.println("--- File Contents (Echoed) ---");

            while ((line = reader.readLine()) != null) {
                System.out.println(line); // Echo the line to the screen
                lineCount++;

                // Count words using split()
                // The regex \\s+ splits by one or more whitespace characters
                String[] words = line.trim().split("\\s+");
                if (words.length > 0 && !words[0].isEmpty()) {
                    wordCount += words.length;
                }

                // Count characters using length()
                // We typically count characters in the original line including spaces, 
                // as that is how the file is stored.
                charCount += line.length();
            }

            System.out.println("\n--- Summary Report ---");
            System.out.println("File Name:      " + fileName);
            System.out.println("Number of lines: " + lineCount);
            System.out.println("Number of words: " + wordCount);
            System.out.println("Number of characters: " + charCount);

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            e.printStackTrace();
        }
    }
}