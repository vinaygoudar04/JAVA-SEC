// Problem 25: Kids With the Greatest Number of Candies
// LeetCode: https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/
// Difficulty: Easy | Concepts: arrays, conditions
// Approach: Find the current maximum, then check candies[i] + extraCandies >= max for each kid.
// Time: O(n) | Space: O(n) for output
//
// Run locally: javac KidsWithTheGreatestNumberOfCandies.java && java Solution

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = 0;
        for (int c : candies) {
            if (c > max) {
                max = c;
            }
        }

        List<Boolean> result = new ArrayList<>();
        for (int c : candies) {
            result.add(c + extraCandies >= max);
        }

        return result;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.kidsWithCandies(new int[]{2, 3, 5, 1, 3}, 3)); // [true, true, true, false, true]
        System.out.println(sol.kidsWithCandies(new int[]{4, 2, 1, 1, 2}, 1)); // [true, false, false, false, false]
    }
}
