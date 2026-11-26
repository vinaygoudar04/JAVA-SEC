// Problem 22: Richest Customer Wealth
// LeetCode: https://leetcode.com/problems/richest-customer-wealth/
// Difficulty: Easy | Concepts: 2D arrays
// Approach: Sum each row (customer) and keep the largest sum.
// Time: O(m * n) | Space: O(1)
//
// Run locally: javac RichestCustomerWealth.java && java Solution

class Solution {
    public int maximumWealth(int[][] accounts) {
        int max = 0;

        for (int i = 0; i < accounts.length; i++) {
            int wealth = 0;
            for (int j = 0; j < accounts[i].length; j++) {
                wealth += accounts[i][j];
            }
            if (wealth > max) {
                max = wealth;
            }
        }

        return max;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.maximumWealth(new int[][]{{1, 2, 3}, {3, 2, 1}}));          // 6
        System.out.println(sol.maximumWealth(new int[][]{{1, 5}, {7, 3}, {3, 5}}));         // 10
        System.out.println(sol.maximumWealth(new int[][]{{2, 8, 7}, {7, 1, 3}, {1, 9, 5}})); // 17
    }
}
