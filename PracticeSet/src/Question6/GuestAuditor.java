package Question6;

import java.util.ArrayList;
import java.util.Arrays;

class GuestListAuditor {

    public void findDuplicates(ArrayList<String> guestList) {
        // Keeps track of duplicates we've already printed so we don't spam the console
        ArrayList<String> alreadyReported = new ArrayList<>();
        boolean duplicatesFound = false;

        System.out.println("Scanning guest list for duplicates...");

        // Outer loop grabs a name at index 'i'
        for (int i = 0; i < guestList.size(); i++) {
            String currentGuest = guestList.get(i);

            // Inner loop compares it with every name that comes AFTER index 'i' (j = i + 1)
            for (int j = i + 1; j < guestList.size(); j++) {
                String comparisonGuest = guestList.get(j);

                // Use .equals() for string comparison, ignoring case sensitivity if desired
                if (currentGuest.equalsIgnoreCase(comparisonGuest)) {

                    // Only print if we haven't already reported this specific duplicate
                    if (!alreadyReported.contains(currentGuest.toLowerCase())) {
                        System.out.println("-> Duplicate found: \"" + currentGuest + "\"");
                        alreadyReported.add(currentGuest.toLowerCase());
                        duplicatesFound = true;
                    }
                    break; // Break inner loop once a match is found for index i
                }
            }
        }

        if (!duplicatesFound) {
            System.out.println("Clean list! No duplicates found.");
        }
    }
}
