/**
 * FileOperationsDemo.java
 *
 * A simple Java program that demonstrates:
 *  1. Writing text to a file
 *  2. Reading text from a file
 *  3. Modifying an existing file
 *
 * Author: [Your Name]
 * Date: [Current Date]
 */

import java.io.*;
import java.nio.file.*;

public class FileOperationsDemo {

    public static void main(String[] args) {
        String fileName = "example.txt";

        // 1. Write to a file
        writeToFile(fileName, "Hello, this is the first line.\n");

        // 2. Read from the file
        readFromFile(fileName);

        // 3. Modify the file (append a new line)
        appendToFile(fileName, "This line was appended later.\n");

        // 4. Read again to see changes
        readFromFile(fileName);

        // 5. Modify specific content (replace text)
        modifyFileContent(fileName, "Hello", "Hi");

        // 6. Final read
        readFromFile(fileName);
    }

    /**
     * Writes given content to a file, overwriting if it exists.
     */
    public static void writeToFile(String fileName, String content) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(content);
            System.out.println("✅ File written successfully: " + fileName);
        } catch (IOException e) {
            System.err.println("❌ Error writing file: " + e.getMessage());
        }
    }

    /**
     * Reads and prints the content of a file.
     */
    public static void readFromFile(String fileName) {
        System.out.println("\n📄 Reading from file: " + fileName);
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("❌ Error reading file: " + e.getMessage());
        }
    }

    /**
     * Appends content to an existing file.
     */
    public static void appendToFile(String fileName, String content) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(content);
            System.out.println("✅ Content appended to file: " + fileName);
        } catch (IOException e) {
            System.err.println("❌ Error appending to file: " + e.getMessage());
        }
    }

    /**
     * Reads the file, replaces all occurrences of oldText with newText,
     * and writes the modified content back.
     */
    public static void modifyFileContent(String fileName, String oldText, String newText) {
        try {
            Path path = Paths.get(fileName);

            // Read all file content into a single string
            String content = new String(Files.readAllBytes(path));

            // Replace the old text with new text
            content = content.replace(oldText, newText);

            // Write the modified content back to the file
            Files.write(path, content.getBytes());

            System.out.println("✅ File content modified successfully: " + fileName);
        } catch (IOException e) {
            System.err.println("❌ Error modifying file: " + e.getMessage());
        }
    }
}
