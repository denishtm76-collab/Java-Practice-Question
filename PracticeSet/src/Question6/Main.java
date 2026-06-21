package Question6;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Create a mock guest list with intentional duplicates
        ArrayList<String> guests = new ArrayList<>(Arrays.asList(
                "Alice", "Bob", "Charlie", "Alice", "David", "Bob", "Edward", "Alice"
        ));

        // Instantiate the auditor and run the check
        GuestListAuditor auditor = new GuestListAuditor();
        auditor.findDuplicates(guests);
    }
}