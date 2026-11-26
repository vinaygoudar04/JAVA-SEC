// Problem 49: Lucky Numbers in a Matrix
// LeetCode: https://leetcode.com/problems/lucky-numbers-in-a-matrix/
// Difficulty: Easy | Concepts: 2D arrays, nested loops
// Approach: For each row find its minimum and column; check that it is also the maximum of that column.
// Time: O(m * n) | Space: O(1) extra
//
// Run locally: javac LuckyNumbersInAMatrix.java && java Solution

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < matrix.length; i++) {
            // find the minimum in this row
            int minCol = 0;
            for (int j = 1; j < matrix[i].length; j++) {
                if (matrix[i][j] < matrix[i][minCol]) {
                    minCol = j;
                }
            }

            // check it is the maximum in its column
            int value = matrix[i][minCol];
            boolean isMax = true;
            for (int k = 0; k < matrix.length; k++) {
                if (matrix[k][minCol] > value) {
                    isMax = false;
                    break;
                }
            }

            if (isMax) {
                result.add(value);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.luckyNumbers(new int[][]{{3, 7, 8}, {9, 11, 13}, {15, 16, 17}}));              // [15]
        System.out.println(sol.luckyNumbers(new int[][]{{1, 10, 4, 2}, {9, 3, 8, 7}, {15, 16, 17, 12}}));     // [12]
        System.out.println(sol.luckyNumbers(new int[][]{{7, 8}, {1, 2}}));                                    // [7]
    }
}
