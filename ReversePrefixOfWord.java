// Problem 16: Reverse Prefix of Word
// LeetCode: https://leetcode.com/problems/reverse-prefix-of-word/
// Difficulty: Easy | Concepts: Strings
// Approach: Find the first index of ch; reverse word[0..index] and append the rest.
// Time: O(n) | Space: O(n)
//
// Run locally: javac ReversePrefixOfWord.java && java Solution

class Solution {
    public String reversePrefix(String word, char ch) {
        int index = word.indexOf(ch);

        if (index == -1) {
            return word;
        }

        String result = "";
        for (int i = index; i >= 0; i--) {
            result += word.charAt(i);
        }

        return result + word.substring(index + 1);
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.reversePrefix("abcdefd", 'd')); // dcbaefd
        System.out.println(sol.reversePrefix("xyxzxe", 'z'));  // zxyxxe
        System.out.println(sol.reversePrefix("abcd", 'z'));    // abcd
    }
}
