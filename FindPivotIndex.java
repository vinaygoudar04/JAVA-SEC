// Problem 30: Find Pivot Index
// LeetCode: https://leetcode.com/problems/find-pivot-index/
// Difficulty: Easy | Concepts: arrays, sums
// Approach: Compute the total sum. Walk left to right: right sum = total - leftSum - nums[i]; return i when they match.
// Time: O(n) | Space: O(1)
//
// Run locally: javac FindPivotIndex.java && java Solution

class Solution {
    public int pivotIndex(int[] nums) {
        int total = 0;
        for (int num : nums) {
            total += num;
        }

        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            int rightSum = total - leftSum - nums[i];
            if (leftSum == rightSum) {
                return i;
            }
            leftSum += nums[i];
        }

        return -1;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.pivotIndex(new int[]{1, 7, 3, 6, 5, 6})); // 3
        System.out.println(sol.pivotIndex(new int[]{1, 2, 3}));          // -1
        System.out.println(sol.pivotIndex(new int[]{2, 1, -1}));         // 0
    }
}
