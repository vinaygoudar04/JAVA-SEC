// Problem 11: Reverse String
// LeetCode: https://leetcode.com/problems/reverse-string/
// Difficulty: Easy | Concepts: String, char[]
// Approach: Two pointers: swap the first and last characters and move inward.
// Time: O(n) | Space: O(1)
//
// Run locally: javac ReverseString.java && java Solution

class Solution {
    public void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;

        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        char[] s = {'h', 'e', 'l', 'l', 'o'};
        sol.reverseString(s);
        System.out.println(new String(s)); // olleh
    }
}
