package Question12;

import java.util.Random;

class SurveyMetrics {

    public void analyzeDistribution(int[] responses) {
        // Size 6 accommodates index positions 0, 1, 2, 3, 4, 5.
        // Index 0 will simply remain unused so ratings match indices perfectly.
        int[] frequency = new int[6];

        // 1. Accumulate frequencies
        for (int rating : responses) {
            // The rating value itself acts as the exact target index
            frequency[rating]++;
        }

        // 2. Display the formatted final metrics report
        System.out.println("Rating | Total Votes | Visual Bar Graph");
        System.out.println("---------------------------------------");
        for (int i = 1; i <= 5; i++) {
            System.out.printf("  %d    |     %2d      | ", i, frequency[i]);

            // Render a mini text-based bar chart for the teacher to view easily
            for (int j = 0; j < frequency[i]; j++) {
                System.out.print("★");
            }
            System.out.println();
        }
    }
}
