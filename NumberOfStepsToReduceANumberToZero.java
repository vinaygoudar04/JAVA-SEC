// Problem 6: Number of Steps to Reduce a Number to Zero
// LeetCode: https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/
// Difficulty: Easy | Concepts: if/else, loops
// Approach: If even divide by 2, otherwise subtract 1; count the steps.
// Time: O(log n) | Space: O(1)
//
// Run locally: javac NumberOfStepsToReduceANumberToZero.java && java Solution

class Solution {
    public int numberOfSteps(int num) {
        int steps = 0;

        while (num > 0) {
            if (num % 2 == 0) {
                num = num / 2;
            } else {
                num = num - 1;
            }
            steps++;
        }

        return steps;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.numberOfSteps(14));  // 6
        System.out.println(sol.numberOfSteps(8));   // 4
        System.out.println(sol.numberOfSteps(123)); // 12
    }
}
