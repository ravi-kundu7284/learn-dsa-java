package org.com.bitMagic;

/**
 * A class demonstrating how to find the single number that occurs an odd number of times in an array.
 * All other numbers in the array occur an even number of times.
 */
public class OddOccurring {

    public static void main(String[] args) {

        System.out.println("=====================================================");
        System.out.println("      Find the Number Occurring an Odd Number of Times    ");
        System.out.println("=====================================================");

        int[] arr = {4, 3, 4, 4, 4, 5, 5};
        System.out.println("Array: {4, 3, 4, 4, 4, 5, 5}");
        System.out.println("Expected answer: 3 (because 3 appears 1 time, which is odd)");
        
        // ---------------------------------------------------------
        // APPROACH 1: Naive Algorithm (Nested Loops)
        // ---------------------------------------------------------
        System.out.println("\n--- Approach 1: Naive Algorithm (Nested Loops) ---");
        /*
         * ALGORITHM: Count occurrences for each element
         * 1. Iterate through each element in the array using an outer loop.
         * 2. For each element, count how many times it appears in the entire array
         *    using an inner loop.
         * 3. If the count is odd (count % 2 != 0), return that element.
         * 
         * WHY IT WORKS:
         * We simply brute-force the problem by counting every single element.
         *
         * Time Complexity: Theta(n^2) - because of the nested loops.
         * Space Complexity: Theta(1) - constant auxiliary space.
         */
        System.out.println("Finding odd occurring element (Naive Algorithm): " + findOddOccurringNaive(arr));

        // ---------------------------------------------------------
        // APPROACH 2: Optimal Algorithm (Bitwise XOR)
        // ---------------------------------------------------------
        System.out.println("\n\n=====================================================");
        System.out.println("--- Approach 2: Optimal Algorithm (Bitwise XOR) ---");
        /*
         * ALGORITHM: Bitwise XOR Trick
         * 1. Initialize a variable 'res' to 0.
         * 2. Iterate through each element in the array.
         * 3. Perform a Bitwise XOR (^) between 'res' and the current element.
         *    res = res ^ arr[i]
         * 4. After the loop, 'res' will hold the odd occurring element.
         *
         * WHY THIS WORKS (Deep Explanation):
         * The Bitwise XOR operator (^) has two magical properties:
         * Property A: x ^ x = 0
         *   (Any number XORed with itself results in 0. So numbers appearing
         *   an EVEN number of times cancel each other out.)
         * Property B: x ^ 0 = x
         *   (Any number XORed with 0 remains unchanged.)
         * Property C: XOR is commutative and associative.
         *   (The order in which we XOR the numbers doesn't matter: a^b^c = a^c^b)
         *
         * Let's dry run the array: {4, 3, 4, 4, 4, 5, 5}
         * We XOR everything: 4 ^ 3 ^ 4 ^ 4 ^ 4 ^ 5 ^ 5
         * Because order doesn't matter, we can group them:
         * (4^4) ^ (4^4) ^ (5^5) ^ 3
         * Using Property A (x^x = 0):
         * (0)   ^ (0)   ^ (0)   ^ 3
         * Using Property B (0^x = x):
         * 0 ^ 3 = 3
         *
         * The result is exactly the number that appeared an odd number of times,
         * because it didn't have a "pair" to cancel it out!
         *
         * Time Complexity: Theta(n) - Single pass through the array.
         * Space Complexity: Theta(1) - Constant auxiliary space.
         */
        System.out.println("Finding odd occurring element (Bitwise XOR): " + findOddOccurringXOR(arr));

    }

    // Helper method for Approach 1
    private static int findOddOccurringNaive(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            // Count occurrences of arr[i]
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            // If count is odd, we found our answer
            if (count % 2 != 0) {
                return arr[i];
            }
        }
        return -1; // Default case (shouldn't happen with valid inputs)
    }

    // Helper method for Approach 2
    private static int findOddOccurringXOR(int[] arr) {
        int res = 0;
        for (int i = 0; i < arr.length; i++) {
            // XOR 'res' with current element
            res = res ^ arr[i];
        }
        return res;
    }
}