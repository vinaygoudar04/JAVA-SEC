// Problem 26: Shuffle the Array
// LeetCode: https://leetcode.com/problems/shuffle-the-array/
// Difficulty: Easy | Concepts: array indexing
// Approach: result[2i] = nums[i] (x part) and result[2i + 1] = nums[i + n] (y part).
// Time: O(n) | Space: O(n)
//
// Run locally: javac ShuffleTheArray.java && java Solution

import java.util.Arrays;

class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] result = new int[2 * n];

        for (int i = 0; i < n; i++) {
            result[2 * i] = nums[i];
            result[2 * i + 1] = nums[i + n];
        }

        return result;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(Arrays.toString(sol.shuffle(new int[]{2, 5, 1, 3, 4, 7}, 3)));       // [2, 3, 5, 4, 1, 7]
        System.out.println(Arrays.toString(sol.shuffle(new int[]{1, 2, 3, 4, 4, 3, 2, 1}, 4))); // [1, 4, 2, 3, 3, 2, 4, 1]
    }
}
