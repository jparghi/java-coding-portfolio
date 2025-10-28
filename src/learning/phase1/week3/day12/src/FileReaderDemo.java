package learning.phase1.week3.day12.src;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Demonstrates try-with-resources for reading from a file.
 */
public class FileReaderDemo {
    public static void main(String[] args) {
        Path path = Path.of("sample_day12.txt");
        try {
            Files.writeString(path, "Learning Java exception handling!\nKeep practicing.");
            try (var reader = Files.newBufferedReader(path)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }
        } catch (IOException ex) {
            System.out.println("File error: " + ex.getMessage());
        }
    }
}
