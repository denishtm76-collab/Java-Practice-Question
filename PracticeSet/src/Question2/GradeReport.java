package Question2;

import java.util.ArrayList;
import java.util.Random;

class GradeReport {

    public void filterGrades(ArrayList<Integer> scores) {
        int studentId = 1;

        // For-each loop to iterate through every score automatically
        for (int score : scores) {
            String evaluation;

            // Conditional chain to filter categories
            if (score >= 90) {
                evaluation = "Distinction";
            } else if (score >= 40) {
                evaluation = "Pass";
            } else {
                evaluation = "Fail";
            }

            // Printed cleanly in columns for a teacher's Gradebook view
            System.out.printf("Student #%03d | Score: %3d | Result: %s%n", studentId, score, evaluation);
            studentId++;
        }
    }
}
