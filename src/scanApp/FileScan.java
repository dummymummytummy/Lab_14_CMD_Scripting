import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.*;
import java.nio.file.*;

public class FileScan {

    public static void main(String[] args) {
        Path filePath;

        if (args != null && args.length > 0) {
            String arg = args[0];
            Path p1 = Paths.get(arg);
            Path p2 = Paths.get("src", arg);

            if (Files.exists(p1)) {
                filePath = p1;
            } else if (Files.exists(p2)) {
                filePath = p2;
            } else {
                System.out.println("File not found: " + arg);
                return;
            }

            inspectFile(filePath);
            return;
        }

        JFileChooser chooser = new JFileChooser(new File("src"));
        chooser.setDialogTitle("Select a text file to inspect");
        chooser.setFileFilter(new FileNameExtensionFilter("Text Files", "txt", "csv", "java", "md"));

        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            filePath = chooser.getSelectedFile().toPath();
            inspectFile(filePath);
        } else {
            System.out.println("No file selected.");
        }
    }

    private static void inspectFile(Path path) {
        long lineCount = 0;
        long wordCount = 0;
        long charCount = 0;

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineCount++;
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    wordCount += trimmed.split("\\s+").length;
                }
                charCount += line.length();
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        System.out.println("File: " + path.toAbsolutePath());
        System.out.println("Lines: " + lineCount);
        System.out.println("Words: " + wordCount);
        System.out.println("Characters: " + charCount);
    }
}
