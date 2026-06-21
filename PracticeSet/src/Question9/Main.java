package Question9;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Instantiate our analyzer for 'server.log'
        LogAnalyzer analyzer = new LogAnalyzer("server.log");

        // Extract and capture the matched lines
        ArrayList<String> errorsList = analyzer.extractErrors();

        // Print out the matching data report
        System.out.println("=== Analysis Complete ===");
        System.out.println("Total Error Substrings Isolated: " + errorsList.size());
        System.out.println("-------------------------");

        for (String errorEntry : errorsList) {
            System.out.println(errorEntry);
        }
    }
}