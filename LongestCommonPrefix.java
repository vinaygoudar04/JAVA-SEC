// Problem 13: Longest Common Prefix
// LeetCode: https://leetcode.com/problems/longest-common-prefix/
// Difficulty: Easy | Concepts: String comparison
// Approach: Compare characters column by column against the first word; stop at the first mismatch.
// Time: O(total characters) | Space: O(1)
//
// Run locally: javac LongestCommonPrefix.java && java Solution

class Solution {
    public String longestCommonPrefix(String[] strs) {
        String first = strs[0];

        for (int i = 0; i < first.length(); i++) {
            char c = first.charAt(i);

            for (int j = 1; j < strs.length; j++) {
                if (i >= strs[j].length() || strs[j].charAt(i) != c) {
                    return first.substring(0, i);
                }
            }
        }

        return first;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.longestCommonPrefix(new String[]{"flower", "flow", "flight"})); // fl
        System.out.println(sol.longestCommonPrefix(new String[]{"dog", "racecar", "car"}));    // (empty)
    }
}
