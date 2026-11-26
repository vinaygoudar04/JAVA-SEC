// Problem 43: Average Salary Excluding the Minimum and Maximum Salary
// LeetCode: https://leetcode.com/problems/average-salary-excluding-the-minimum-and-maximum-salary/
// Difficulty: Easy | Concepts: arrays, min/max
// Approach: One loop for total, min and max; answer = (total - min - max) / (n - 2).
// Time: O(n) | Space: O(1)
//
// Run locally: javac AverageSalaryExcludingTheMinimumAndMaximumSalary.java && java Solution

class Solution {
    public double average(int[] salary) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int total = 0;

        for (int s : salary) {
            total += s;
            if (s < min) {
                min = s;
            }
            if (s > max) {
                max = s;
            }
        }

        return (double) (total - min - max) / (salary.length - 2);
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.average(new int[]{4000, 3000, 1000, 2000})); // 2500.0
        System.out.println(sol.average(new int[]{1000, 2000, 3000}));       // 2000.0
    }
}
