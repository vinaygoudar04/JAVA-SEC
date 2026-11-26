// Problem 46: Search a 2D Matrix II
// LeetCode: https://leetcode.com/problems/search-a-2d-matrix-ii/
// Difficulty: Easy | Concepts: 2D arrays
// Approach: Simple nested-loop approach: check every cell. (Faster idea for later: start at the top-right corner.)
// Time: O(m * n) | Space: O(1)
//
// Run locally: javac SearchA2DMatrixII.java && java Solution

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == target) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[][] matrix = {
                {1, 4, 7, 11, 15},
                {2, 5, 8, 12, 19},
                {3, 6, 9, 16, 22},
                {10, 13, 14, 17, 24},
                {18, 21, 23, 26, 30}
        };
        System.out.println(sol.searchMatrix(matrix, 5));  // true
        System.out.println(sol.searchMatrix(matrix, 20)); // false
    }
}
