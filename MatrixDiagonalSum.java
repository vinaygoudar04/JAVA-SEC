// Problem 48: Matrix Diagonal Sum
// LeetCode: https://leetcode.com/problems/matrix-diagonal-sum/
// Difficulty: Easy | Concepts: 2D arrays
// Approach: Add mat[i][i] and mat[i][n-1-i]; when n is odd the centre is added twice, so subtract it once.
// Time: O(n) | Space: O(1)
//
// Run locally: javac MatrixDiagonalSum.java && java Solution

class Solution {
    public int diagonalSum(int[][] mat) {
        int n = mat.length;
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += mat[i][i];          // primary diagonal
            sum += mat[i][n - 1 - i];  // secondary diagonal
        }

        if (n % 2 == 1) {
            sum -= mat[n / 2][n / 2];  // centre counted twice
        }

        return sum;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.diagonalSum(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));                         // 25
        System.out.println(sol.diagonalSum(new int[][]{{1, 1, 1, 1}, {1, 1, 1, 1}, {1, 1, 1, 1}, {1, 1, 1, 1}})); // 8
        System.out.println(sol.diagonalSum(new int[][]{{5}}));                                                     // 5
    }
}
