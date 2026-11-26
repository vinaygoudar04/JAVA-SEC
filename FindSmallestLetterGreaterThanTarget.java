// Problem 39: Find Smallest Letter Greater Than Target
// LeetCode: https://leetcode.com/problems/find-smallest-letter-greater-than-target/
// Difficulty: Easy | Concepts: arrays, conditions
// Approach: Letters are sorted, so return the first letter bigger than target; if none, return letters[0].
// Time: O(n) | Space: O(1)
//
// Run locally: javac FindSmallestLetterGreaterThanTarget.java && java Solution

class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        for (char c : letters) {
            if (c > target) {
                return c;
            }
        }
        return letters[0];
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.nextGreatestLetter(new char[]{'c', 'f', 'j'}, 'a'));      // c
        System.out.println(sol.nextGreatestLetter(new char[]{'c', 'f', 'j'}, 'c'));      // f
        System.out.println(sol.nextGreatestLetter(new char[]{'x', 'x', 'y', 'y'}, 'z')); // x
    }
}
