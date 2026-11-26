// Problem 5: Count the Digits That Divide a Number
// LeetCode: https://leetcode.com/problems/count-the-digits-that-divide-a-number/
// Difficulty: Easy | Concepts: digits, modulus
// Approach: Take each digit with % 10 and check whether the original number is divisible by it. (Also covers problem 8 in the list, which is the same problem.)
// Time: O(log n) | Space: O(1)
//
// Run locally: javac CountTheDigitsThatDivideANumber.java && java Solution

class Solution {
    public int countDigits(int num) {
        int count = 0;
        int temp = num;

        while (temp > 0) {
            int digit = temp % 10;

            if (num % digit == 0) { // digits are never 0 for this problem
                count++;
            }

            temp = temp / 10;
        }

        return count;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.countDigits(7));    // 1
        System.out.println(sol.countDigits(121));  // 2
        System.out.println(sol.countDigits(1248)); // 4
    }
}
