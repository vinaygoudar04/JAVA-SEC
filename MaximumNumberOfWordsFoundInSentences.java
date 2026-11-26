// Problem 35: Maximum Number of Words Found in Sentences
// LeetCode: https://leetcode.com/problems/maximum-number-of-words-found-in-sentences/
// Difficulty: Easy | Concepts: arrays, strings
// Approach: Words = spaces + 1. Count spaces in each sentence and keep the maximum.
// Time: O(total characters) | Space: O(1)
//
// Run locally: javac MaximumNumberOfWordsFoundInSentences.java && java Solution

class Solution {
    public int mostWordsFound(String[] sentences) {
        int max = 0;

        for (String sentence : sentences) {
            int words = 1;
            for (int i = 0; i < sentence.length(); i++) {
                if (sentence.charAt(i) == ' ') {
                    words++;
                }
            }
            if (words > max) {
                max = words;
            }
        }

        return max;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        String[] s1 = {"alice and bob love leetcode", "i think so too", "this is great thanks very much"};
        System.out.println(sol.mostWordsFound(s1)); // 6
        String[] s2 = {"please wait", "continue to fight", "continue to win"};
        System.out.println(sol.mostWordsFound(s2)); // 3
    }
}
