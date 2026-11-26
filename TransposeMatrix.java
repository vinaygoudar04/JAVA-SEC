// Problem 47: Transpose Matrix
// LeetCode: https://leetcode.com/problems/transpose-matrix/
// Difficulty: Easy | Concepts: 2D arrays
// Approach: Create an n x m result and set result[j][i] = matrix[i][j].
// Time: O(m * n) | Space: O(m * n)
//
// Run locally: javac TransposeMatrix.java && java Solution

import java.util.Arrays;

class Solution {
    public int[][] transpose(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] result = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[j][i] = matrix[i][j];
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(Arrays.deepToString(sol.transpose(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}})));
        // [[1, 4, 7], [2, 5, 8], [3, 6, 9]]
        System.out.println(Arrays.deepToString(sol.transpose(new int[][]{{1, 2, 3}, {4, 5, 6}})));
        // [[1, 4], [2, 5], [3, 6]]
    }
}
