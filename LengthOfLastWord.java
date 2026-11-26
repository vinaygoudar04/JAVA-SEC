// Problem 12: Length of Last Word
// LeetCode: https://leetcode.com/problems/length-of-last-word/
// Difficulty: Easy | Concepts: String methods
// Approach: Start from the end, skip trailing spaces, then count letters until the next space.
// Time: O(n) | Space: O(1)
//
// Run locally: javac LengthOfLastWord.java && java Solution

class Solution {
    public int lengthOfLastWord(String s) {
        int i = s.length() - 1;

        // skip spaces at the end
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }

        int length = 0;
        while (i >= 0 && s.charAt(i) != ' ') {
            length++;
            i--;
        }

        return length;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.lengthOfLastWord("Hello World"));                 // 5
        System.out.println(sol.lengthOfLastWord("   fly me   to   the moon  ")); // 4
        System.out.println(sol.lengthOfLastWord("luffy is still joyboy"));       // 6
    }
}
