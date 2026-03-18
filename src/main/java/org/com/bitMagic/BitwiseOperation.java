package org.com.bitMagic;

/**
 * A class demonstrating various bitwise operations in Java.
 * It includes examples of Bitwise AND, OR, XOR, Left Shift, Right Shift, Unsigned Right Shift, and NOT operations.
 */
public class BitwiseOperation {

    /**
     * The main method that executes the bitwise operations.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {

        // Initialize variables
        // x = 3 in binary is: 0000 ... 0011
        int x = 3;
        // y = 6 in binary is: 0000 ... 0110
        int y = 6;

        /*
        Bitwise AND (&)
        Compares each bit of the first operand to the corresponding bit of the second operand.
        If both bits are 1, the corresponding result bit is set to 1. Otherwise, it is set to 0.
        0011 & 0110 = 0010 (which is 2 in decimal)
         */
        System.out.print("Bitwise AND Operation : ");
        System.out.println(x & y); // Output: 2

        /*
        Bitwise OR (|)
        Compares each bit of the first operand to the corresponding bit of the second operand.
        If either bit is 1, the corresponding result bit is set to 1. Otherwise, it is set to 0.
        0011 | 0110 = 0111 (which is 7 in decimal)
         */
        System.out.print("Bitwise OR Operation : ");
        System.out.println(x | y); // Output: 7

        /*
        Bitwise XOR (^)
        Compares each bit of the first operand to the corresponding bit of the second operand.
        If the bits are different, the corresponding result bit is set to 1. Otherwise, it is set to 0.
        0011 ^ 0110 = 0101 (which is 5 in decimal)
         */
        System.out.print("Bitwise XOR Operation : ");
        System.out.println(x ^ y); // Output: 5

        /*
        Bitwise Left Shift (<<)
        Shifts the bits of the first operand to the left by the number of positions specified by the second operand.
        Each shift left is equivalent to multiplying by 2.
        3 << 6 means 3 * 2^6 = 3 * 64 = 192
        0000 0011 shifted left 6 times becomes 1100 0000
         */
        System.out.print("Bitwise Left Shift << Operation : ");
        System.out.println(x << y); // Output: 192

        /*
        Bitwise Right Shift (>>)
        Shifts the bits of the first operand to the right by the number of positions specified by the second operand.
        Each shift right is equivalent to dividing by 2 (discarding remainder).
        Sign bit is preserved (fills with 0 for positive numbers, 1 for negative numbers).
        3 >> 6 means 3 / 2^6 = 0
        0000 0011 shifted right 6 times becomes 0000 0000
         */
        System.out.print("Bitwise Right Shift >> Operation : ");
        System.out.println(x >> y); // Output: 0

        /*
        Bitwise Unsigned Right Shift (>>>)
        Shifts the bits of the operand to the right by the specified number of positions.
        Unlike '>>', it always fills the leftmost bits with 0s, regardless of the original sign.
        Let's test with a negative number (-3).
        -3 in 32-bit binary is: 11111111111111111111111111111101
        -3 >>> 1 shifts right by 1, filling with 0: 01111111111111111111111111111110
        This results in the positive number 2147483646.
         */
        int z = -3;
        System.out.print("Bitwise Unsigned Right Shift >>> Operation (-3 >>> 1) : ");
        System.out.println(z >>> 1); // Output: 2147483646

        /*
        Bitwise Not (~)
        Inverts all the bits of the operand. It changes 1 to 0 and 0 to 1.
        In two's complement arithmetic, ~x is equivalent to -(x + 1).
        ~3 = -(3 + 1) = -4
         */
        System.out.print("Bitwise Not Operation : ");
        System.out.println(~x); // Output: -4

    }
}