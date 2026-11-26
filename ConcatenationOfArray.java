// Problem 27: Concatenation of Array
// LeetCode: https://leetcode.com/problems/concatenation-of-array/
// Difficulty: Easy | Concepts: arrays
// Approach: Create an array of size 2n; ans[i] = ans[i + n] = nums[i].
// Time: O(n) | Space: O(n)
//
// Run locally: javac ConcatenationOfArray.java && java Solution

import java.util.Arrays;

class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] ans = new int[2 * n];

        for (int i = 0; i < n; i++) {
            ans[i] = nums[i];
            ans[i + n] = nums[i];
        }

        return ans;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(Arrays.toString(sol.getConcatenation(new int[]{1, 2, 1})));    // [1, 2, 1, 1, 2, 1]
        System.out.println(Arrays.toString(sol.getConcatenation(new int[]{1, 3, 2, 1}))); // [1, 3, 2, 1, 1, 3, 2, 1]
    }
}
