// Problem 45: Count Items Matching a Rule
// LeetCode: https://leetcode.com/problems/count-items-matching-a-rule/
// Difficulty: Easy | Concepts: arrays, strings
// Approach: Map ruleKey to a column index (type=0, color=1, name=2), then count items whose value at that index equals ruleValue.
// Time: O(n) | Space: O(1)
//
// Run locally: javac CountItemsMatchingARule.java && java Solution

import java.util.Arrays;
import java.util.List;

class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int index;
        if (ruleKey.equals("type")) {
            index = 0;
        } else if (ruleKey.equals("color")) {
            index = 1;
        } else {
            index = 2; // "name"
        }

        int count = 0;
        for (List<String> item : items) {
            if (item.get(index).equals(ruleValue)) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        List<List<String>> items = Arrays.asList(
                Arrays.asList("phone", "blue", "pixel"),
                Arrays.asList("computer", "silver", "lenovo"),
                Arrays.asList("phone", "gold", "iphone"));
        System.out.println(sol.countMatches(items, "color", "silver")); // 1
        System.out.println(sol.countMatches(items, "type", "phone"));   // 2
    }
}
