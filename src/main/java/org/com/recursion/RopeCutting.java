package org.com.recursion;

/**
 * A class demonstrating a recursive solution to the Rope Cutting problem.
 */
public class RopeCutting {

    /**
     * Recursively calculates the maximum number of pieces a rope can be cut into.
     *
     * @param n The length of the rope.
     * @param a The length of the first possible piece.
     * @param b The length of the second possible piece.
     * @param c The length of the third possible piece.
     * @return The maximum number of pieces, or -1 if it's impossible to cut the rope completely.
     */
    static int maxPieces(int n, int a, int b, int c) {
        // BASE CASE 1: If the rope length is 0, it means we have successfully cut
        // the entire rope into valid pieces. No more cuts can be made, so we return 0.
        if (n == 0) {
            return 0;
        }
        
        // BASE CASE 2: If the rope length is negative, it means the last cut was invalid
        // (e.g., rope length was 2, and we tried to cut a piece of length 3).
        // We return -1 to signify that this path is not a valid solution.
        if (n < 0) {
            return -1;
        }

        // RECURSIVE STEP:
        // Try cutting the rope with each of the three possible piece lengths (a, b, c).
        // The result of each recursive call is the maximum number of pieces for the REMAINING rope.
        int resA = maxPieces(n - a, a, b, c);
        int resB = maxPieces(n - b, a, b, c);
        int resC = maxPieces(n - c, a, b, c);

        // Find the maximum result among the three recursive calls.
        // Math.max will correctly handle cases where one or more results are -1.
        // For example, Math.max(2, -1) is 2.
        int maxOfSubproblems = Math.max(resA, Math.max(resB, resC));

        // If maxOfSubproblems is -1, it means ALL three recursive calls failed to find a solution
        // (i.e., they all returned -1). Therefore, the current problem for length 'n' is also unsolvable.
        if (maxOfSubproblems == -1) {
            return -1;
        }

        // If we reach here, it means at least one of the subproblems was solvable.
        // The total number of pieces for the current state 'n' is the best solution from the
        // subproblems (maxOfSubproblems) plus the one cut we just made (+1).
        return maxOfSubproblems + 1;
    }

    public static void main(String[] args) {
        int n1 = 5, a1 = 2, b1 = 5, c1 = 1;
        System.out.println("Rope length: " + n1 + ", Pieces: {" + a1 + ", " + b1 + ", " + c1 + "}");
        System.out.println("Maximum pieces: " + maxPieces(n1, a1, b1, c1)); // Expected: 5 (5 pieces of 1)
        System.out.println("--------------------");

        int n2 = 23, a2 = 12, b2 = 9, c2 = 11;
        System.out.println("Rope length: " + n2 + ", Pieces: {" + a2 + ", " + b2 + ", " + c2 + "}");
        System.out.println("Maximum pieces: " + maxPieces(n2, a2, b2, c2)); // Expected: 2 (12 + 11)
        System.out.println("--------------------");

        int n3 = 9, a3 = 2, b3 = 2, c3 = 2;
        System.out.println("Rope length: " + n3 + ", Pieces: {" + a3 + ", " + b3 + ", " + c3 + "}");
        System.out.println("Maximum pieces: " + maxPieces(n3, a3, b3, c3)); // Expected: -1 (Impossible)
        System.out.println("--------------------");
    }
}