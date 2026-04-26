package utils;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {

    private final StringBuilder logBuffer = new StringBuilder();

    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /*
     * INFO level log
     */
    public void info(String message) {
        log("INFO", message);
    }

    /*
     * WARNING level log
     */
    public void warn(String message) {
        log("WARN", message);
    }

    /*
     * ERROR level log
     */
    public void error(String message) {
        log("ERROR", message);
    }

    /*
     * Core logging method
     */
    private void log(String level, String message) {

        String timestamp =
                LocalDateTime.now().format(formatter);

        logBuffer
                .append("[")
                .append(timestamp)
                .append("] ")
                .append(level)
                .append(" : ")
                .append(message)
                .append("\n");
    }

    /*
     * Get all logs
     */
    public String getLogs() {
        return logBuffer.toString();
    }

    /*
     * Clear logs
     */
    public void clear() {
        logBuffer.setLength(0);
    }

    //Write To File
    public void writeToFile() {

    try (FileWriter writer =
         new FileWriter("src/logs/system.log", true)) {

        writer.write(getLogs());
        writer.flush();

        System.out.println("[INFO] system.log created/updated successfully");

    } catch (IOException e) {
        System.out.println("Log file error: " + e.getMessage());
    }
}
    /*
     * Demo
     */
    public void demo() {

        System.out.println("=== Logger Utility Demo ===");

        info("System started");
        info("Emergency request received");
        warn("High traffic in rescue route");
        error("Ambulance delay detected");

        System.out.println("\n--- Logs ---");
        System.out.println(getLogs());
         writeToFile();   // 👈 THIS CREATES system.log
    }
}