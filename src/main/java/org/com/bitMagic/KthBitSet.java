package org.com.bitMagic;

/**
 * A class demonstrating how to check if the Kth bit of a number is set (1) or not (0).
 */
public class KthBitSet {

    public static void main(String[] args) {

        System.out.println("=====================================================");
        System.out.println("            Check if Kth Bit is Set or Not           ");
        System.out.println("=====================================================");

        int n = 5; // Binary: 0000...0101
        System.out.println("Number (n): " + n);
        System.out.println("Binary representation: " + Integer.toBinaryString(n));

        // ---------------------------------------------------------
        // APPROACH 1: Using Left Shift (<<) Operator
        // ---------------------------------------------------------
        System.out.println("\n--- Approach 1: Using Left Shift (<<) ---");
        /*
         * Explanation:
         * 1. Left shift the number '1' by 'k' positions: (1 << k).
         *    This creates a mask where ONLY the k-th bit is set to 1.
         * 2. Perform a bitwise AND (&) between the original number 'n' and the mask.
         * 3. If the result is non-zero, it means the k-th bit in 'n' was 1 (set).
         *    If the result is zero, the k-th bit was 0 (not set).
         *
         * Note: k is typically 0-indexed (0th bit is the least significant bit, on the far right).
         */
        int k1 = 2; // We want to check the 2nd bit (0-indexed)
        System.out.println("Checking " + k1 + "-th bit (0-indexed)...");
        
        // 1 << 2 creates the mask: 0000...0100
        // n (5) is: 0000...0101
        // (n & (1 << k1)) -> (0101 & 0100) -> 0100 (which is non-zero)
        if ((n & (1 << k1)) != 0) {
            System.out.println("Result: Yes, the " + k1 + "-th bit is SET (1).");
        } else {
            System.out.println("Result: No, the " + k1 + "-th bit is NOT SET (0).");
        }


        // ---------------------------------------------------------
        // APPROACH 2: Using Right Shift (>>) Operator
        // ---------------------------------------------------------
        System.out.println("\n\n=====================================================");
        System.out.println("--- Approach 2: Using Right Shift (>>) ---");
        /*
         * Explanation:
         * 1. Right shift the original number 'n' by 'k' positions: (n >> k).
         *    This brings the k-th bit to the 0th position (least significant bit).
         * 2. Perform a bitwise AND (&) between the shifted number and 1.
         * 3. If the result is 1, the k-th bit was set.
         *    If the result is 0, the k-th bit was not set.
         */
        int k2 = 1; // We want to check the 1st bit (0-indexed)
        System.out.println("Checking " + k2 + "-th bit (0-indexed)...");
        
        // n >> 1 brings the 1st bit of 5 (0101) to the 0th position: 0010
        // (0010 & 0001) -> 0000 (which is 0)
        if (((n >> k2) & 1) == 1) {
            System.out.println("Result: Yes, the " + k2 + "-th bit is SET (1).");
        } else {
            System.out.println("Result: No, the " + k2 + "-th bit is NOT SET (0).");
        }
        
        
        // Let's test again for a bit that IS set using Right Shift
        int k3 = 0; // The 0th bit
        System.out.println("\nChecking " + k3 + "-th bit (0-indexed) using Right Shift...");
        // n >> 0 is still 0101. (0101 & 0001) -> 0001 (which is 1)
        if (((n >> k3) & 1) == 1) {
            System.out.println("Result: Yes, the " + k3 + "-th bit is SET (1).");
        } else {
            System.out.println("Result: No, the " + k3 + "-th bit is NOT SET (0).");
        }

    }
}