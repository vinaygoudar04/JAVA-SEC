// Problem 29: Find the Highest Altitude
// LeetCode: https://leetcode.com/problems/find-the-highest-altitude/
// Difficulty: Easy | Concepts: running total
// Approach: Keep a running altitude starting at 0 and track the highest value seen.
// Time: O(n) | Space: O(1)
//
// Run locally: javac FindTheHighestAltitude.java && java Solution

class Solution {
    public int largestAltitude(int[] gain) {
        int altitude = 0;
        int highest = 0;

        for (int g : gain) {
            altitude += g;
            if (altitude > highest) {
                highest = altitude;
            }
        }

        return highest;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.largestAltitude(new int[]{-5, 1, 5, 0, -7}));         // 1
        System.out.println(sol.largestAltitude(new int[]{-4, -3, -2, -1, 4, 3, 2})); // 0
    }
}
