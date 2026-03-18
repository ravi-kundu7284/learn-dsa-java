package org.com.bitMagic;

/**
 * A class demonstrating how to count the number of set bits (1s) in a number.
 * This is also known as calculating the Hamming Weight.
 */
public class BitSetCount {

    public static void main(String[] args) {

        System.out.println("=====================================================");
        System.out.println("             Count Number of Set Bits (1s)           ");
        System.out.println("=====================================================");

        int n = 7; // Binary: 0000...0111
        System.out.println("Number (n): " + n);
        System.out.println("Binary representation: " + Integer.toBinaryString(n));

        // ---------------------------------------------------------
        // APPROACH 1: Naive Algorithm
        // ---------------------------------------------------------
        System.out.println("\n--- Approach 1: Naive Algorithm ---");
        /*
         * ALGORITHM: Iterate through all bits
         * 1. Initialize a count variable to 0.
         * 2. Iterate through all the bits of the number while n > 0.
         * 3. In each iteration, perform a Bitwise AND between n and 1 (n & 1).
         *    This checks if the least significant bit (LSB) is 1.
         * 4. If the result is 1, increment the count.
         * 5. Perform a Bitwise Right Shift on n by 1 (n = n >> 1) to bring the next bit to the LSB position.
         * 6. Repeat until the number becomes 0.
         * Time Complexity: Theta(Total number of bits in n) - usually 32 iterations for an int.
         */
        int temp1 = n;
        int count1 = 0;
        while (temp1 > 0) {
            // Check if the last bit is 1
            if ((temp1 & 1) == 1) {
                count1++;
            }
            // Shift right to bring the next bit to the LSB position
            temp1 = temp1 >> 1;
        }
        System.out.println("Count of set bits (Naive Algorithm): " + count1);

        // ---------------------------------------------------------
        // APPROACH 2: Brian Kernighan's Algorithm
        // ---------------------------------------------------------
        System.out.println("\n\n=====================================================");
        System.out.println("--- Approach 2: Brian Kernighan's Algorithm ---");
        /*
         * ALGORITHM: Brian Kernighan's Algorithm (Clear lowest set bit)
         * 1. This is a highly efficient algorithm to count set bits.
         * 2. It uses a mathematical property of binary numbers: Subtracting 1 from a number flips all the
         *    bits after the rightmost set bit (including the rightmost set bit itself).
         *    For example:
         *    n     = 10  -> 1010
         *    n - 1 =  9  -> 1001
         * 3. If we perform Bitwise AND of n and (n - 1), it clears the rightmost set bit.
         *    n & (n - 1) -> 1010 & 1001 = 1000 (The rightmost 1 is turned into 0)
         * 4. We initialize a counter to 0, and repeatedly apply n = n & (n - 1) until n becomes 0,
         *    incrementing the counter each time.
         *    The number of iterations equals exactly the number of set bits.
         * Time Complexity: Theta(Number of set bits in n) - much faster than Theta(total bits).
         */
        int temp2 = n;
        int count2 = 0;
        System.out.println("Tracing Brian Kernighan's Algorithm:");
        while (temp2 > 0) {
            System.out.println("  Current n: " + temp2 + " (" + Integer.toBinaryString(temp2) + ")");
            // Clear the lowest set bit
            temp2 = temp2 & (temp2 - 1);
            count2++;
        }
        System.out.println("Count of set bits (Brian Kernighan's Algorithm): " + count2);

        // ---------------------------------------------------------
        // APPROACH 3: Lookup Table Algorithm
        // ---------------------------------------------------------
        System.out.println("\n\n=====================================================");
        System.out.println("--- Approach 3: Lookup Table Algorithm ---");
        /*
         * ALGORITHM: Lookup Table Algorithm (Precomputed Array)
         * 1. We precompute the number of set bits for all numbers from 0 to 255 (8 bits).
         *    This table size is 256. The value at index 'i' in the table holds the number of set bits in 'i'.
         * 2. A 32-bit integer can be broken down into four 8-bit chunks.
         * 3. We can count the set bits by shifting the original 32-bit number 8 bits at a time,
         *    extracting the 8-bit chunk using a bitmask (n & 0xff), and looking up the set bits
         *    count for that chunk in our precomputed table.
         * 4. We sum the counts from the 4 lookups to get the total number of set bits.
         * Time Complexity: Theta(1) - Constant time for 32-bit integers after Theta(1) preprocessing.
         */
        int[] table = new int[256];
        table[0] = 0;
        for (int i = 1; i < 256; i++) {
            // To compute the set bits for 'i', we take the set bits of 'i / 2' (which is i >> 1)
            // and add 1 if 'i' is odd (i & 1).
            table[i] = (i & 1) + table[i / 2];
        }

        int temp3 = n;
        int count3 = table[temp3 & 0xff]; // First 8 bits
        temp3 = temp3 >> 8;
        count3 += table[temp3 & 0xff]; // Next 8 bits
        temp3 = temp3 >> 8;
        count3 += table[temp3 & 0xff]; // Next 8 bits
        temp3 = temp3 >> 8;
        count3 += table[temp3 & 0xff]; // Final 8 bits

        System.out.println("Count of set bits (Lookup Table Algorithm): " + count3);

        // ---------------------------------------------------------
        // APPROACH 4: Java's Built-in Method
        // ---------------------------------------------------------
        System.out.println("\n\n=====================================================");
        System.out.println("--- Approach 4: Java Built-in Method ---");
        /*
         * ALGORITHM: Parallel Counting / SWAR (SIMD Within A Register)
         * Java's Integer.bitCount() uses an advanced algorithm known as parallel counting.
         * It groups bits together and adds them in parallel without using loops.
         * It operates at the JVM level and is highly optimized.
         */
        int count4 = Integer.bitCount(n);
        System.out.println("Count of set bits (Integer.bitCount Algorithm): " + count4);

    }
}