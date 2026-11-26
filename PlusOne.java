// Problem 31: Plus One
// LeetCode: https://leetcode.com/problems/plus-one/
// Difficulty: Easy | Concepts: arrays, conditions
// Approach: From the last digit: if it is less than 9, add 1 and return; otherwise set it to 0 and carry. If all were 9, make a new array starting with 1.
// Time: O(n) | Space: O(n) worst case
//
// Run locally: javac PlusOne.java && java Solution

import java.util.Arrays;

class Solution {
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0; // 9 becomes 0, carry continues
        }

        // all digits were 9, e.g. 999 -> 1000
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(Arrays.toString(sol.plusOne(new int[]{1, 2, 3})));    // [1, 2, 4]
        System.out.println(Arrays.toString(sol.plusOne(new int[]{4, 3, 2, 1}))); // [4, 3, 2, 2]
        System.out.println(Arrays.toString(sol.plusOne(new int[]{9, 9})));       // [1, 0, 0]
    }
}
