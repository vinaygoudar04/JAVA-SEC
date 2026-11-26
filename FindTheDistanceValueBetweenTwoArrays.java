// Problem 44: Find the Distance Value Between Two Arrays
// LeetCode: https://leetcode.com/problems/find-the-distance-value-between-two-arrays/
// Difficulty: Easy | Concepts: nested loops
// Approach: For each element of arr1, check all of arr2; count it only if every |a - b| > d.
// Time: O(n * m) | Space: O(1)
//
// Run locally: javac FindTheDistanceValueBetweenTwoArrays.java && java Solution

class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int count = 0;

        for (int a : arr1) {
            boolean ok = true;
            for (int b : arr2) {
                if (Math.abs(a - b) <= d) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.findTheDistanceValue(new int[]{4, 5, 8}, new int[]{10, 9, 1, 8}, 2));              // 2
        System.out.println(sol.findTheDistanceValue(new int[]{1, 4, 2, 3}, new int[]{-4, -3, 6, 10, 20, 30}, 3)); // 2
        System.out.println(sol.findTheDistanceValue(new int[]{2, 1, 100, 3}, new int[]{-5, -2, 10, -3, 7}, 6));   // 1
    }
}
