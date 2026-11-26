// Problem 7: Find Common Factors
// LeetCode: https://leetcode.com/problems/find-common-factors/
// Difficulty: Easy | Concepts: loops, modulus
// Approach: Try every number from 1 to min(a, b) and count those that divide both.
// Time: O(min(a, b)) | Space: O(1)
//
// Run locally: javac FindCommonFactors.java && java Solution

class Solution {
    public int commonFactors(int a, int b) {
        int count = 0;
        int smaller = Math.min(a, b);

        for (int i = 1; i <= smaller; i++) {
            if (a % i == 0 && b % i == 0) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.commonFactors(12, 6)); // 4
        System.out.println(sol.commonFactors(25, 30)); // 2
    }
}
