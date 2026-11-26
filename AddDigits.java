// Problem 3: Add Digits
// LeetCode: https://leetcode.com/problems/add-digits/
// Difficulty: Easy | Concepts: arithmetic, loops
// Approach: Keep summing the digits until only one digit is left.
// Time: O(log n) | Space: O(1)
//
// Run locally: javac AddDigits.java && java Solution

class Solution {
    public int addDigits(int num) {
        while (num >= 10) {
            int sum = 0;

            while (num > 0) {
                sum += num % 10;
                num = num / 10;
            }

            num = sum;
        }

        return num;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.addDigits(38)); // 2
        System.out.println(sol.addDigits(0));  // 0
    }
}
