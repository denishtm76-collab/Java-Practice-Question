package Question4;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

class SalesRecorder {
    private final String targetFileName;

    public SalesRecorder(String targetFileName) {
        this.targetFileName = targetFileName;
    }

    public void exportWeeklyLog(double[] sales) {
        // Try-with-resources handles closing the streams automatically when finished
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(targetFileName))) {

            // Loop through the fixed array using a for-each loop
            for (double s : sales) {
                // BufferedWriter only accepts text-based character values
                bw.write(String.valueOf(s));
                // Creates a platform-dependent new line separator (\n or \r\n)
                bw.newLine();
            }

            System.out.println("Success: Logs completely compiled into '" + targetFileName + "'.");

        } catch (IOException e) {
            System.err.println("File Stream Error: Could not compile data log to disk: " + e.getMessage());
        }
    }
}
