import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileScan {

    public static void main(String[] args) {

        File fileToScan = null;

        if (args.length > 0) {
            // User passed the file name from cmd line
            String fileName = args[0];

            // file must be inside the SAME directory we run from
            fileToScan = new File(fileName);

            if (!fileToScan.exists()) {
                System.out.println("ERROR: File not found: " + fileName);
                return;
            }

            System.out.println("Scanning via CMD argument: " + fileName);

        } else {

            JFileChooser chooser = new JFileChooser();
            chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));

            int result = chooser.showOpenDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                fileToScan = chooser.getSelectedFile();
            } else {
                System.out.println("No file selected.");
                return;
            }
        }

                int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(fileToScan))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);

                lineCount++;

                String[] words = line.trim().split("\\s+");

                if (!line.trim().isEmpty()) {
                    wordCount += words.length;
                }

                charCount += line.length();
            }

            System.out.println("\n----- FILE SUMMARY -----");
            System.out.println("File Name: " + fileToScan.getName());
            System.out.println("Number of Lines: " + lineCount);
            System.out.println("Number of Words: " + wordCount);
            System.out.println("Number of Characters: " + charCount);

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }
}