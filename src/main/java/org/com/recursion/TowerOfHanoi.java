package org.com.recursion;

/**
 * A class demonstrating the recursive solution to the Tower of Hanoi problem.
 */
public class TowerOfHanoi {

    /**
     * Recursively prints the steps to move 'n' disks from a source rod to a destination rod
     * using an auxiliary rod.
     *
     * @param n           The number of disks to move.
     * @param source      The starting rod (e.g., 'A').
     * @param destination The target rod (e.g., 'C').
     * @param auxiliary   The helper rod (e.g., 'B').
     */
    static void towerOfHanoi(int n, char source, char destination, char auxiliary) {
        /*
         * BASE CASE:
         * If there is only 1 disk left to move, we simply move it directly from
         * the 'source' rod to the 'destination' rod. We don't need the auxiliary rod.
         */
        if (n == 1) {
            System.out.println("Move disk 1 from " + source + " to " + destination);
            return;
        }

        /*
         * RECURSIVE STEP:
         * The problem of moving 'n' disks can be broken down into 3 smaller steps:
         *
         * Step 1: Move the top (n-1) disks from the 'source' rod to the 'auxiliary' rod.
         *         To do this, we use the 'destination' rod as a temporary helper.
         *         After this step, the largest disk (disk 'n') is alone on the 'source' rod,
         *         and the other (n-1) disks are stacked on the 'auxiliary' rod.
         */
        towerOfHanoi(n - 1, source, auxiliary, destination);

        /*
         * Step 2: Now that the largest disk (disk 'n') is exposed on the 'source' rod
         *         and the 'destination' rod is empty (or holds larger disks),
         *         we can simply move disk 'n' directly to the 'destination' rod.
         */
        System.out.println("Move disk " + n + " from " + source + " to " + destination);

        /*
         * Step 3: Finally, we need to move the (n-1) disks that we left on the
         *         'auxiliary' rod over to the 'destination' rod (on top of disk 'n').
         *         To do this, we use the now-empty 'source' rod as a temporary helper.
         */
        towerOfHanoi(n - 1, auxiliary, destination, source);
    }

    public static void main(String[] args) {
        int numberOfDisks = 3; // Let's use 3 disks for a manageable output
        System.out.println("Tower of Hanoi with " + numberOfDisks + " disks:");
        System.out.println("Source Rod: A, Auxiliary Rod: B, Destination Rod: C\n");
        System.out.println("Steps:");
        System.out.println("--------------------");
        // Initial call to move all disks from A to C using B as a helper
        towerOfHanoi(numberOfDisks, 'A', 'C', 'B');
        System.out.println("--------------------");
    }
}