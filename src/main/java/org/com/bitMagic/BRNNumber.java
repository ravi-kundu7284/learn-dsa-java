package org.com.bitMagic;

/**
 * A class demonstrating Binary Representation of negative numbers.
 * In Java, negative numbers are represented using "Two's Complement".
 */
public class BRNNumber {

    public static void main(String[] args) {

        System.out.println("=====================================================");
        System.out.println("      Binary Representation of Negative Numbers      ");
        System.out.println("=====================================================");

        // ---------------------------------------------------------
        // APPROACH 1: Conceptual Walkthrough (Two's Complement)
        // ---------------------------------------------------------
        System.out.println("\n--- Approach 1: Conceptual Walkthrough (Two's Complement) ---");
        /*
         * Explanation:
         * To represent a negative number in binary, modern computers use Two's Complement.
         * The process is:
         * 1. Get the binary representation of the positive counterpart.
         * 2. Flip all bits (One's Complement).
         * 3. Add 1 to the result.
         */
        int number = 5;
        System.out.println("Let's find the binary representation of -5");
        
        System.out.println("\nStep 1: Find the binary of the positive number (5)");
        // 5 in 32-bit: 00000000000000000000000000000101
        String bin5 = String.format("%32s", Integer.toBinaryString(number)).replace(' ', '0');
        System.out.println("5 in 32-bit       : " + bin5);

        System.out.println("\nStep 2: Find the One's Complement (invert all bits: 0 -> 1, 1 -> 0)");
        // Invert bits using ~ (Bitwise NOT)
        int onesComplement = ~number;
        String binOnesComp = Integer.toBinaryString(onesComplement);
        System.out.println("One's Complement  : " + binOnesComp);

        System.out.println("\nStep 3: Find the Two's Complement (Add 1 to the One's Complement)");
        // Add 1
        int twosComplement = onesComplement + 1;
        String binTwosComp = Integer.toBinaryString(twosComplement);
        System.out.println("Two's Complement  : " + binTwosComp);
        
        System.out.println("\nResult:");
        System.out.println("Decimal value of Two's Complement: " + twosComplement);
        System.out.println("Library Verification (Integer.toBinaryString(-5)):");
        System.out.println(Integer.toBinaryString(-5));


        // ---------------------------------------------------------
        // APPROACH 2: Mathematical Conversion using Bitwise Operations
        // ---------------------------------------------------------
        System.out.println("\n\n=====================================================");
        System.out.println("--- Approach 2: Using Bitwise Operations in Code ---");
        /*
         * Explanation:
         * You can easily convert a positive number x to a negative number -x programmatically
         * by applying the Two's Complement formula directly in your code.
         * Formula: -x = (~x) + 1
         */
        int x = 10;
        int negativeX = (~x) + 1;
        System.out.println("Original positive number: " + x);
        System.out.println("Calculated negative using (~x) + 1: " + negativeX);


        // ---------------------------------------------------------
        // APPROACH 3: Manual Bit Extraction (Right Shift and AND)
        // ---------------------------------------------------------
        System.out.println("\n\n=====================================================");
        System.out.println("--- Approach 3: Manual Bit Extraction ---");
        /*
         * Explanation:
         * To visualize how a negative number is stored in memory bit by bit,
         * we can iterate through all 32 bits (for an int) starting from the most
         * significant bit (index 31) to the least significant bit (index 0).
         * By shifting the number to the right by 'i' positions and applying Bitwise AND with 1,
         * we extract just the least significant bit of that shifted value.
         */
        int negativeNumber = -5;
        System.out.print("Manually extracted binary of " + negativeNumber + " : ");
        
        // We iterate through 31 to 0 bit positions
        for (int i = 31; i >= 0; i--) {
            // Right shift the number by i positions and AND with 1 to extract the bit
            int bit = (negativeNumber >> i) & 1;
            System.out.print(bit);
            
            // Add a space every 8 bits for readability
            if (i % 8 == 0) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}