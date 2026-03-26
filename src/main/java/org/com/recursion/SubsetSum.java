package org.com.recursion;

/**
 * A class to find the count of subsets that sum up to a given value.
 */
public class SubsetSum {

    /**
     * Recursively counts the number of subsets with a given sum.
     *
     * @param arr The array of numbers (the set).
     * @param sum The target sum to find.
     * @param n   The number of elements to consider from the start of the array.
     * @return The total count of subsets that add up to 'sum'.
     */
    static int countSubsets(int[] arr, int sum, int n) {
        /*
         * BASE CASE:
         * This is the most crucial part of the recursion. We stop when we have
         * considered all 'n' elements (i.e., when n becomes 0).
         *
         * If n is 0, it means we have an empty set of elements to choose from.
         * - If the 'sum' we are looking for is also 0, then we have found exactly ONE valid subset:
         *   the empty subset {}. So, we return 1.
         * - If the 'sum' is not 0, it's impossible to form that sum with an empty set.
         *   So, we return 0.
         */
        if (n == 0) {
            return (sum == 0) ? 1 : 0;
        }

        /*
         * RECURSIVE STEP (The "Include/Exclude" Pattern):
         * For the last element of the current subarray (arr[n-1]), we have two choices:
         *
         * 1. EXCLUDE the element: We don't include arr[n-1] in our subset.
         *    We then need to find the number of subsets that sum to 'sum' using the
         *    remaining n-1 elements.
         *
         * 2. INCLUDE the element: We include arr[n-1] in our subset.
         *    This means we now need to find the number of subsets that sum to
         *    'sum - arr[n-1]' using the remaining n-1 elements.
         *
         * The total number of subsets is the sum of the counts from both choices.
         *
         * Let's trace for arr = {10, 5}, sum = 15, n = 2:
         *
         *                             countSubsets({10, 5}, 15, 2)
         *                                      /               \
         *                 (Exclude 5)         /                 \ (Include 5)
         *                                    /                   \
         *             countSubsets({10}, 15, 1)        countSubsets({10}, 10, 1)
         *                      /         \                      /           \
         *    (Exclude 10)     /           \ (Include 10)       / (Exclude 10) \ (Include 10)
         *                    /             \                  /               \
         *  countSubsets({},15,0)  countSubsets({},5,0)  countSubsets({},10,0)  countSubsets({},0,0)
         *         |                       |                  |                   |
         *      (Base Case)           (Base Case)        (Base Case)         (Base Case)
         *      RETURN 0                RETURN 0           RETURN 0            RETURN 1
         *
         * The results bubble up:
         * - countSubsets({10}, 15, 1) returns 0 + 0 = 0
         * - countSubsets({10}, 10, 1) returns 0 + 1 = 1
         * - The final call returns 0 + 1 = 1. So there is 1 subset.
         */

        // Choice 1: Exclude arr[n-1]
        int excludeCount = countSubsets(arr, sum, n - 1);
        
        // Choice 2: Include arr[n-1]
        // We only try to include the element if its value is not greater than the remaining sum.
        int includeCount = 0;
        if (arr[n - 1] <= sum) {
            includeCount = countSubsets(arr, sum - arr[n - 1], n - 1);
        }

        return excludeCount + includeCount;
    }

    public static void main(String[] args) {
        int[] arr1 = {10, 20, 15};
        int sum1 = 25;
        System.out.println("Array: {10, 20, 15}, Sum: " + sum1);
        System.out.println("Number of subsets with the given sum: " + countSubsets(arr1, sum1, arr1.length)); // Expected: 1 ({10, 15})
        System.out.println("--------------------");

        int[] arr2 = {1, 2, 3, 4, 5};
        int sum2 = 6;
        System.out.println("Array: {1, 2, 3, 4, 5}, Sum: " + sum2);
        System.out.println("Number of subsets with the given sum: " + countSubsets(arr2, sum2, arr2.length)); // Expected: 3 ({1, 5}, {2, 4}, {1, 2, 3})
        System.out.println("--------------------");
        
        int[] arr3 = {2, 5, 6, 10};
        int sum3 = 8;
        System.out.println("Array: {2, 5, 6, 10}, Sum: " + sum3);
        System.out.println("Number of subsets with the given sum: " + countSubsets(arr3, sum3, arr3.length)); // Expected: 1 ({2, 6})
        System.out.println("--------------------");
    }
}