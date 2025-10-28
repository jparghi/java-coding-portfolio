package learning.phase1.week3.day12.src;

import java.io.BufferedReader;
import java.io.FileReader;

/**
 * Buggy file reader that never closes the resource and ignores IOExceptions.
 */
public class FileReaderDemoBug {
    public static void main(String[] args) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("sample_day12.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (Exception ignored) {
        }
    }
}
