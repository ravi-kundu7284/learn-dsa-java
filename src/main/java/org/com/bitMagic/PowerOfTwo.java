package org.com.bitMagic;

/**
 * A class demonstrating how to check if a number is a power of two using bitwise operations.
 */
public class PowerOfTwo {

    public static void main(String[] args) {

        System.out.println("=====================================================");
        System.out.println("             Check if a Number is a Power of Two     ");
        System.out.println("=====================================================");

        int n1 = 16; // 16 is a power of 2 (2^4)
        int n2 = 18; // 18 is NOT a power of 2
        
        System.out.println("Number 1 (n1): " + n1 + " (Binary: " + Integer.toBinaryString(n1) + ")");
        System.out.println("Number 2 (n2): " + n2 + " (Binary: " + Integer.toBinaryString(n2) + ")");

        // ---------------------------------------------------------
        // APPROACH 1: Naive Algorithm (Iterative Division)
        // ---------------------------------------------------------
        System.out.println("\n--- Approach 1: Naive Algorithm ---");
        /*
         * ALGORITHM: Iterative Division by 2
         * 1. If the number is 0, it's not a power of two.
         * 2. Repeatedly divide the number by 2 as long as it is divisible by 2.
         * 3. If we end up with 1, the number was a power of two.
         *    If it becomes odd at any point before reaching 1, it's not.
         * Time Complexity: Theta(log n)
         */
        System.out.println("Checking " + n1 + " (Naive): " + isPowerOfTwoNaive(n1));
        System.out.println("Checking " + n2 + " (Naive): " + isPowerOfTwoNaive(n2));


        // ---------------------------------------------------------
        // APPROACH 2: Brian Kernighan's Algorithm (Bitwise Trick)
        // ---------------------------------------------------------
        System.out.println("\n\n=====================================================");
        System.out.println("--- Approach 2: Brian Kernighan's Algorithm (Bitwise AND) ---");
        /*
         * ALGORITHM: Brian Kernighan's Algorithm (Clear lowest set bit)
         * 1. A number 'n' which is a power of two has exactly ONE bit set to 1 in its binary representation.
         *    Example: 16 = 10000, 8 = 1000, 4 = 100, 2 = 10, 1 = 1.
         * 2. If we subtract 1 from a power of 2, all bits after the 1 become 1s, and the 1 becomes a 0.
         *    Example: 16 - 1 = 15 -> 01111
         * 3. Therefore, doing a Bitwise AND of 'n' and 'n - 1' will yield 0 ONLY IF 'n' has exactly one set bit.
         *    16 & 15 -> 10000 & 01111 = 00000 (0)
         *    18 & 17 -> 10010 & 10001 = 10000 (16 != 0)
         * 4. We also need to check that 'n' is greater than 0, as 0 and negative numbers are not powers of two.
         * Time Complexity: Theta(1) - Constant time
         */
        System.out.println("Checking " + n1 + " (Brian Kernighan): " + isPowerOfTwoBitwise(n1));
        System.out.println("Checking " + n2 + " (Brian Kernighan): " + isPowerOfTwoBitwise(n2));

        // ---------------------------------------------------------
        // APPROACH 3: Integer.bitCount() Algorithm
        // ---------------------------------------------------------
        System.out.println("\n\n=====================================================");
        System.out.println("--- Approach 3: Using Integer.bitCount() ---");
        /*
         * ALGORITHM: Count Set Bits
         * 1. Since a power of two has exactly ONE set bit, we can just count the number of set bits.
         * 2. If the count is exactly 1 (and the number is > 0), it's a power of two.
         * Time Complexity: Theta(1) - Constant time using built-in method
         */
        System.out.println("Checking " + n1 + " (bitCount): " + (n1 > 0 && Integer.bitCount(n1) == 1));
        System.out.println("Checking " + n2 + " (bitCount): " + (n2 > 0 && Integer.bitCount(n2) == 1));

    }

    // Helper method for Approach 1
    private static boolean isPowerOfTwoNaive(int n) {
        if (n == 0) return false;
        
        while (n != 1) {
            // If the number is odd before reaching 1, it's not a power of 2
            if (n % 2 != 0) {
                return false;
            }
            n = n / 2;
        }
        return true;
    }

    // Helper method for Approach 2
    private static boolean isPowerOfTwoBitwise(int n) {
        // Must be greater than 0, and n & (n - 1) must be 0
        return (n > 0) && ((n & (n - 1)) == 0);
    }
}