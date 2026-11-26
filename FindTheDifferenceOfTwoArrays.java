// Problem 34: Find the Difference of Two Arrays
// LeetCode: https://leetcode.com/problems/find-the-difference-of-two-arrays/
// Difficulty: Easy | Concepts: arrays, loops
// Approach: For each value in one array, scan the other array with a loop; add it if not found and not already added (no HashSet needed).
// Time: O(n * m) | Space: O(n + m)
//
// Run locally: javac FindTheDifferenceOfTwoArrays.java && java Solution

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> answer = new ArrayList<>();
        answer.add(onlyInFirst(nums1, nums2));
        answer.add(onlyInFirst(nums2, nums1));
        return answer;
    }

    // values in a that are not in b, without duplicates
    private List<Integer> onlyInFirst(int[] a, int[] b) {
        List<Integer> result = new ArrayList<>();

        for (int x : a) {
            boolean found = false;
            for (int y : b) {
                if (x == y) {
                    found = true;
                    break;
                }
            }
            if (!found && !result.contains(x)) {
                result.add(x);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.findDifference(new int[]{1, 2, 3}, new int[]{2, 4, 6}));       // [[1, 3], [4, 6]]
        System.out.println(sol.findDifference(new int[]{1, 2, 3, 3}, new int[]{1, 1, 2, 2})); // [[3], []]
    }
}
