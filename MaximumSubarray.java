// Problem 38: Maximum Subarray
// LeetCode: https://leetcode.com/problems/maximum-subarray/
// Difficulty: Easy | Concepts: loops, variables
// Approach: Basic approach with two variables: keep a running sum; if it drops below 0, start fresh. Track the best sum seen. (A nested-loop version is too slow for LeetCode's large inputs.)
// Time: O(n) | Space: O(1)
//
// Run locally: javac MaximumSubarray.java && java Solution

class Solution {
    public int maxSubArray(int[] nums) {
        int best = nums[0];
        int current = 0;

        for (int num : nums) {
            current = current + num;

            if (current > best) {
                best = current;
            }
            if (current < 0) {
                current = 0; // a negative running sum never helps, start again
            }
        }

        return best;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4})); // 6
        System.out.println(sol.maxSubArray(new int[]{1}));                             // 1
        System.out.println(sol.maxSubArray(new int[]{5, 4, -1, 7, 8}));                // 23
        System.out.println(sol.maxSubArray(new int[]{-3, -1, -2}));                    // -1
    }
}
