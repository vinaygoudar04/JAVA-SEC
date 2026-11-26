// Problem 41: Assign Cookies
// LeetCode: https://leetcode.com/problems/assign-cookies/
// Difficulty: Easy | Concepts: arrays, sorting
// Approach: Sort both arrays. Give the smallest cookie that satisfies the least greedy child, moving forward with two indexes.
// Time: O(n log n + m log m) | Space: O(1) extra
//
// Run locally: javac AssignCookies.java && java Solution

import java.util.Arrays;

class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int child = 0;
        int cookie = 0;

        while (child < g.length && cookie < s.length) {
            if (s[cookie] >= g[child]) {
                child++; // this child is content
            }
            cookie++;    // cookie is used or too small
        }

        return child;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.findContentChildren(new int[]{1, 2, 3}, new int[]{1, 1})); // 1
        System.out.println(sol.findContentChildren(new int[]{1, 2}, new int[]{1, 2, 3})); // 2
    }
}
