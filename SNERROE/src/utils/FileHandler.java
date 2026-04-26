package utils;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    /*
     * Write text data to file
     */
    public void writeToFile(String filePath, String data) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(filePath))) {

            writer.write(data);

        } catch (IOException e) {

            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    /*
     * Append data to file
     */
    public void appendToFile(String filePath, String data) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(filePath, true))) {

            writer.newLine();
            writer.write(data);

        } catch (IOException e) {

            System.out.println("Error appending file: " + e.getMessage());
        }
    }

    /*
     * Read file line by line
     */
    public List<String> readFile(String filePath) {

        List<String> lines = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }

        } catch (IOException e) {

            System.out.println("Error reading file: " + e.getMessage());
        }

        return lines;
    }

    /*
     * Read file as single string
     */
    public String readFileAsString(String filePath) {

        StringBuilder content = new StringBuilder();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }

        } catch (IOException e) {

            System.out.println("Error reading file: " + e.getMessage());
        }

        return content.toString();
    }

    /*
     * Demo Method
     */
    public void demo() {

        System.out.println("=== File Handler Demo ===");

        String path = "data/emergency-log.txt";

        writeToFile(path, "Emergency System Started");

        appendToFile(path, "Disaster detected in Zone A");

        appendToFile(path, "Ambulance dispatched");

        List<String> logs = readFile(path);

        System.out.println("File Content:");

        for (String log : logs) {
            System.out.println(log);
        }
    }
}