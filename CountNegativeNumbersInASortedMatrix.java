// Problem 50: Count Negative Numbers in a Sorted Matrix
// LeetCode: https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/
// Difficulty: Easy | Concepts: 2D arrays
// Approach: Simple nested-loop approach: visit every cell and count values below 0.
// Time: O(m * n) | Space: O(1)
//
// Run locally: javac CountNegativeNumbersInASortedMatrix.java && java Solution

class Solution {
    public int countNegatives(int[][] grid) {
        int count = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] < 0) {
                    count++;
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[][] grid = {{4, 3, 2, -1}, {3, 2, 1, -1}, {1, 1, -1, -2}, {-1, -1, -2, -3}};
        System.out.println(sol.countNegatives(grid));                       // 8
        System.out.println(sol.countNegatives(new int[][]{{3, 2}, {1, 0}})); // 0
    }
}
