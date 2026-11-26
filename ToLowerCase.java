// Problem 20: To Lower Case
// LeetCode: https://leetcode.com/problems/to-lower-case/
// Difficulty: Easy | Concepts: String methods
// Approach: For each uppercase letter 'A'-'Z', add 32 to get its lowercase letter (ASCII).
// Time: O(n) | Space: O(n)
//
// Run locally: javac ToLowerCase.java && java Solution

class Solution {
    public String toLowerCase(String s) {
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c >= 'A' && c <= 'Z') {
                c = (char) (c + 32);
            }

            result += c;
        }

        return result;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.toLowerCase("Hello"));  // hello
        System.out.println(sol.toLowerCase("here"));   // here
        System.out.println(sol.toLowerCase("LOVELY")); // lovely
    }
}
