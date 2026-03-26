package org.com.recursion;

/**
 * A class to generate all subsets (the power set) of a given string using recursion.
 */
public class GenSubset {

    /**
     * Recursively generates and prints all subsets of a string.
     *
     * @param str The original string (representing the set of characters).
     * @param current The current subset being built during the recursion.
     * @param index The current index in the original string to consider.
     */
    static void generateSubsets(String str, String current, int index) {
        // BASE CASE:
        // If we have processed all characters of the original string (index reaches the end),
        // then the 'current' string represents a complete subset. We print it.
        if (index == str.length()) {
            // Print the subset, using quotes to make empty subset visible.
            System.out.println("\"" + current + "\"");
            return;
        }

        /*
         * RECURSIVE STEP (The "Include/Exclude" Pattern):
         * For each character at the current 'index', we have two choices:
         * 1. We can EXCLUDE the character from our subset.
         * 2. We can INCLUDE the character in our subset.
         * By exploring both paths for every character, we generate all possible combinations.
         *
         * Let's trace for str = "AB":
         *
         *                             generateSubsets("AB", "", 0)
         *                                      /               \
         *                 (Exclude 'A')       /                 \ (Include 'A')
         *                                    /                   \
         *                  generateSubsets("AB", "", 1)      generateSubsets("AB", "A", 1)
         *                             /         \                  /           \
         *           (Exclude 'B')    /           \ (Include 'B')  / (Exclude 'B') \ (Include 'B')
         *                           /             \              /               \
         *  generateSubsets("AB","",2)  gen("AB","B",2)   gen("AB","A",2)    gen("AB","AB",2)
         *         |                       |                  |                   |
         *      (Base Case)           (Base Case)        (Base Case)         (Base Case)
         *      PRINT ""                PRINT "B"          PRINT "A"           PRINT "AB"
         */

        // Choice 1: EXCLUDE the character at str.charAt(index).
        // We don't add the character to 'current' and simply move to the next index.
        generateSubsets(str, current, index + 1);

        // Choice 2: INCLUDE the character at str.charAt(index).
        // We append the character to 'current' and then move to the next index.
        generateSubsets(str, current + str.charAt(index), index + 1);
    }

    public static void main(String[] args) {
        String str1 = "AB";
        System.out.println("Generating all subsets for the set: {" + str1 + "}");
        System.out.println("--------------------");
        // Initial call to the recursive function.
        // Start with an empty subset ("") at index 0.
        generateSubsets(str1, "", 0);
        System.out.println("--------------------");

        String str2 = "ABC";
        System.out.println("\nGenerating all subsets for the set: {" + str2 + "}");
        System.out.println("--------------------");
        generateSubsets(str2, "", 0);
        System.out.println("--------------------");
    }
}