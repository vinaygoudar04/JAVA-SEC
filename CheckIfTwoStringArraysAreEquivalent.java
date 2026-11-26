// Problem 17: Check If Two String Arrays are Equivalent
// LeetCode: https://leetcode.com/problems/check-if-two-string-arrays-are-equivalent/
// Difficulty: Easy | Concepts: Strings, arrays
// Approach: Join each array into one string, then compare with equals().
// Time: O(n) | Space: O(n)
//
// Run locally: javac CheckIfTwoStringArraysAreEquivalent.java && java Solution

class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        String first = "";
        for (String part : word1) {
            first += part;
        }

        String second = "";
        for (String part : word2) {
            second += part;
        }

        return first.equals(second);
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.arrayStringsAreEqual(new String[]{"ab", "c"}, new String[]{"a", "bc"})); // true
        System.out.println(sol.arrayStringsAreEqual(new String[]{"a", "cb"}, new String[]{"ab", "c"})); // false
    }
}
