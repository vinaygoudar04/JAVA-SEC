// Problem 28: Build Array from Permutation
// LeetCode: https://leetcode.com/problems/build-array-from-permutation/
// Difficulty: Easy | Concepts: arrays
// Approach: ans[i] = nums[nums[i]] for every index i.
// Time: O(n) | Space: O(n)
//
// Run locally: javac BuildArrayFromPermutation.java && java Solution

import java.util.Arrays;

class Solution {
    public int[] buildArray(int[] nums) {
        int[] ans = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            ans[i] = nums[nums[i]];
        }

        return ans;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(Arrays.toString(sol.buildArray(new int[]{0, 2, 1, 5, 3, 4}))); // [0, 1, 2, 4, 5, 3]
        System.out.println(Arrays.toString(sol.buildArray(new int[]{5, 0, 1, 2, 3, 4}))); // [4, 5, 0, 1, 2, 3]
    }
}
