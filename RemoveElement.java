// Problem 32: Remove Element
// LeetCode: https://leetcode.com/problems/remove-element/
// Difficulty: Easy | Concepts: arrays, loops
// Approach: Keep a write index k; copy every value that is not val to nums[k].
// Time: O(n) | Space: O(1)
//
// Run locally: javac RemoveElement.java && java Solution

class Solution {
    public int removeElement(int[] nums, int val) {
        int k = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[k] = nums[i];
                k++;
            }
        }

        return k;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.removeElement(new int[]{3, 2, 2, 3}, 3));             // 2
        System.out.println(sol.removeElement(new int[]{0, 1, 2, 2, 3, 0, 4, 2}, 2)); // 5
    }
}
