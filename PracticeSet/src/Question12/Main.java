package Question12;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Mock data generation: Create an array of 50 sample customer ratings
        int[] rawSurveyResponses = new int[50];
        Random random = new Random();

        for (int i = 0; i < rawSurveyResponses.length; i++) {
            // Generates numbers 1, 2, 3, 4, or 5
            rawSurveyResponses[i] = random.nextInt(5) + 1;
        }

        // Run the distribution analysis engine
        SurveyMetrics metrics = new SurveyMetrics();
        System.out.println("=== 50 Customer Feedback Survey Logs ===");
        metrics.analyzeDistribution(rawSurveyResponses);
    }
}