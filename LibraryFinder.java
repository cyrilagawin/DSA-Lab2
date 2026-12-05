
public class LibraryFinder {

    // Finds the index of the first occurence of target in items. Returns index of first found or -1 if not found
    public static int findFirst(String[] items, String target) {
        System.out.println("Searching for target: \"" + target + "\"");
        if (target == null) {
            System.out.println("target params is null \n");
            return -1;
        }

        if (items == null) {
            System.out.println("items parameter is null \n");
            return -1;
        }

        for (int i = 0; i < items.length; i++) {
            if (target.equals(items[i])) {
                System.out.println("Match found at index " + i + "\n");
                return i;
            }
        }

        System.out.println("Target not found in the list \n");
        return -1;
    }

    // Counts all occurrences of targets in items, returns number of matches found, or 0 if none
    public static int countMatches(String[] items, String target) {
        System.out.println("Counting matches for target: \"" + target + "\"");
        if (target == null) {
            System.out.println("target params is null \n");
            return 0;
        }

        if (items == null) {
            System.out.println("items parameter is null \n");
            return 0;
        }

        int count = 0;
        for (String item : items) {
            if (target.equals(item)) {
                count++;
            }
        }

        System.out.println("Total matches found for \"" + target + "\": " + count + "\n");
        return count;
    }

    public static void main(String[] args) {
        // Trace table from pseudocode
        String[] shelf = {"C", "Java", "DSA", "Java", "SQL"};

        System.out.println("=== Find First Method Test Case ===");
        findFirst(shelf, "C"); // Target first : 0
        findFirst(shelf, "Java"); // Target duplicate: 4
        findFirst(shelf, "SQL"); // Target last: 4
        findFirst(shelf, "Python"); // Target missing: -1

        System.out.println("\n=== Count Matches Method Test Case ===");
        countMatches(shelf, "Java"); // Count repeating: 2
        countMatches(shelf, "C"); // Count single: 1
        countMatches(shelf, "Python"); // Count missing: 0

        // Null safety demo
        System.out.println("\n=== Null Safety Demo Test Case ===");
        String[] withNulls = {"Java", null, "SQL"};
        findFirst(withNulls, null); // With a null target: -1

    }
}
