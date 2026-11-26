// Problem 21: Running Sum of 1d Array
// LeetCode: https://leetcode.com/problems/running-sum-of-1d-array/
// Difficulty: Easy | Concepts: arrays, loops
// Approach: Each element becomes itself plus the previous running sum.
// Time: O(n) | Space: O(1) extra
//
// Run locally: javac RunningSumOf1dArray.java && java Solution

import java.util.Arrays;

class Solution {
    public int[] runningSum(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            nums[i] = nums[i] + nums[i - 1];
        }
        return nums;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(Arrays.toString(sol.runningSum(new int[]{1, 2, 3, 4})));    // [1, 3, 6, 10]
        System.out.println(Arrays.toString(sol.runningSum(new int[]{3, 1, 2, 10, 1}))); // [3, 4, 6, 16, 17]
    }
}
