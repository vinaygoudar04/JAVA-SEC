// Problem 33: Move Zeroes
// LeetCode: https://leetcode.com/problems/move-zeroes/
// Difficulty: Easy | Concepts: arrays, loops
// Approach: Copy all non-zero values to the front in order, then fill the rest with 0.
// Time: O(n) | Space: O(1)
//
// Run locally: javac MoveZeroes.java && java Solution

import java.util.Arrays;

class Solution {
    public void moveZeroes(int[] nums) {
        int k = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[k] = nums[i];
                k++;
            }
        }

        while (k < nums.length) {
            nums[k] = 0;
            k++;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] nums = {0, 1, 0, 3, 12};
        sol.moveZeroes(nums);
        System.out.println(Arrays.toString(nums)); // [1, 3, 12, 0, 0]
    }
}
