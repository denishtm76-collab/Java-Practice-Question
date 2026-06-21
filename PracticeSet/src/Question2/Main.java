package Question2;

import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // 1. Initialize and populate the list with 100 random scores
        ArrayList<Integer> examScores = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < 100; i++) {
            // Generates random scores between 0 and 100
            examScores.add(random.nextInt(101));
        }

        // 2. Instantiate the reporter and run the filter logic
        GradeReport report = new GradeReport();
        System.out.println("=========================================");
        System.out.println("       STUDENT PERFORMANCE REPORT        ");
        System.out.println("=========================================");
        report.filterGrades(examScores);
    }
}