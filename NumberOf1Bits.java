// Problem 4: Number of 1 Bits
// LeetCode: https://leetcode.com/problems/number-of-1-bits/
// Difficulty: Easy | Concepts: loops, arithmetic
// Approach: Check the last bit with n & 1, then shift right by one (>>> also works for negative numbers).
// Time: O(32) | Space: O(1)
//
// Run locally: javac NumberOf1Bits.java && java Solution

class Solution {
    public int hammingWeight(int n) {
        int count = 0;

        while (n != 0) {
            count += n & 1; // 1 if the last bit is set
            n = n >>> 1;    // move to the next bit
        }

        return count;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.hammingWeight(11));         // 3
        System.out.println(sol.hammingWeight(128));        // 1
        System.out.println(sol.hammingWeight(2147483645)); // 30
    }
}
