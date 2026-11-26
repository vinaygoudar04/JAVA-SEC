// Problem 42: Can Make Arithmetic Progression From Sequence
// LeetCode: https://leetcode.com/problems/can-make-arithmetic-progression-from-sequence/
// Difficulty: Easy | Concepts: arrays, arithmetic
// Approach: Sort the array; every neighbouring difference must equal the first difference.
// Time: O(n log n) | Space: O(1) extra
//
// Run locally: javac CanMakeArithmeticProgressionFromSequence.java && java Solution

import java.util.Arrays;

class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
        Arrays.sort(arr);
        int diff = arr[1] - arr[0];

        for (int i = 2; i < arr.length; i++) {
            if (arr[i] - arr[i - 1] != diff) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.canMakeArithmeticProgression(new int[]{3, 5, 1})); // true
        System.out.println(sol.canMakeArithmeticProgression(new int[]{1, 2, 4})); // false
    }
}
