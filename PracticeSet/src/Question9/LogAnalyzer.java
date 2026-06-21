package Question9;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Handles processing and filtering server log files.
 */
class LogAnalyzer {
    private final String logFilePath;

    public LogAnalyzer(String logFilePath) {
        this.logFilePath = logFilePath;
    }

    /**
     * Reads the log file and extracts all lines flagged with "ERROR".
     * @return An ArrayList containing only error logs.
     */
    public ArrayList<String> extractErrors() {
        ArrayList<String> errorLogs = new ArrayList<>();
        File file = new File(logFilePath);

        // Try-with-resources handles closing the Scanner automatically
        try (Scanner fileScanner = new Scanner(file)) {

            // Loop through the file line by line
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();

                // Filter condition: Check if the string pattern exists in the current line
                if (line.contains("ERROR")) {
                    errorLogs.add(line);
                }
            }

        } catch (FileNotFoundException e) {
            System.err.println("Execution Error: Could not locate the file at '" + logFilePath + "'");
        }

        return errorLogs;
    }
}
