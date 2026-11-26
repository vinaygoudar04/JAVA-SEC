// Problem 15: Detect Capital
// LeetCode: https://leetcode.com/problems/detect-capital/
// Difficulty: Easy | Concepts: characters, conditions
// Approach: Count capital letters. Valid if: all capitals, no capitals, or only the first letter is capital.
// Time: O(n) | Space: O(1)
//
// Run locally: javac DetectCapital.java && java Solution

class Solution {
    public boolean detectCapitalUse(String word) {
        int capitals = 0;

        for (int i = 0; i < word.length(); i++) {
            if (Character.isUpperCase(word.charAt(i))) {
                capitals++;
            }
        }

        if (capitals == word.length()) {
            return true; // USA
        }
        if (capitals == 0) {
            return true; // leetcode
        }
        return capitals == 1 && Character.isUpperCase(word.charAt(0)); // Google
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.detectCapitalUse("USA"));    // true
        System.out.println(sol.detectCapitalUse("FlaG"));   // false
        System.out.println(sol.detectCapitalUse("Google")); // true
    }
}
