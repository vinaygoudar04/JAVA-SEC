// Problem 23: Find Numbers with Even Number of Digits
// LeetCode: https://leetcode.com/problems/find-numbers-with-even-number-of-digits/
// Difficulty: Easy | Concepts: arrays, numbers
// Approach: Count the digits of each number by dividing by 10; count numbers with an even digit count.
// Time: O(n * d) | Space: O(1)
//
// Run locally: javac FindNumbersWithEvenNumberOfDigits.java && java Solution

class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;

        for (int num : nums) {
            int digits = 0;
            while (num > 0) {
                digits++;
                num = num / 10;
            }
            if (digits % 2 == 0) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.findNumbers(new int[]{12, 345, 2, 6, 7896})); // 2
        System.out.println(sol.findNumbers(new int[]{555, 901, 482, 1771})); // 1
    }
}
