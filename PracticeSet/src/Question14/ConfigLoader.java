package Question14;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

class ConfigLoader {
    private final String fileName;

    public ConfigLoader(String fileName) {
        this.fileName = fileName;
    }

    public void loadConfiguration() {
        try {
            // Attempt the primary task
            readConfig();
            System.out.println("Application settings loaded successfully.");

        } catch (FileNotFoundException e) {
            // Exception-driven fallback logic kicks in here
            System.out.println("Warning: '" + fileName + "' not found. Initializing fallback routine...");
            createDefaultConfig();

        } catch (IOException e) {
            System.err.println("Critical Error: Unable to read system stream: " + e.getMessage());
        }
    }

    private void readConfig() throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            System.out.println("--- Reading Configuration ---");
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("-> " + line);
            }
            System.out.println("-----------------------------");
        }
    }


    private void createDefaultConfig() {
        File file = new File(fileName);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            // Write default properties
            bw.write("theme=dark");
            bw.newLine();
            bw.write("autosave=true");
            bw.newLine();
            bw.write("max_connections=10");
            bw.newLine();

            System.out.println("Success: Generated a fresh '" + fileName + "' with system default values.");

        } catch (IOException e) {
            System.err.println("Fatal Error: Failed to create recovery file: " + e.getMessage());
        }
    }
}