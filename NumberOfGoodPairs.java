// Problem 24: Number of Good Pairs
// LeetCode: https://leetcode.com/problems/number-of-good-pairs/
// Difficulty: Easy | Concepts: nested loops
// Approach: Check every pair (i, j) with i < j and count equal values.
// Time: O(n^2) | Space: O(1)
//
// Run locally: javac NumberOfGoodPairs.java && java Solution

class Solution {
    public int numIdenticalPairs(int[] nums) {
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    count++;
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.numIdenticalPairs(new int[]{1, 2, 3, 1, 1, 3})); // 4
        System.out.println(sol.numIdenticalPairs(new int[]{1, 1, 1, 1}));       // 6
        System.out.println(sol.numIdenticalPairs(new int[]{1, 2, 3}));          // 0
    }
}
