// Problem 1: Fizz Buzz
// LeetCode: https://leetcode.com/problems/fizz-buzz/
// Difficulty: Easy | Concepts: if/else, for loop
// Approach: Loop from 1 to n; check divisibility by 15 first, then 3, then 5.
// Time: O(n) | Space: O(1) extra
//
// Run locally: javac FizzBuzz.java && java Solution

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> fizzBuzz(int n) {
        List<String> answer = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0) {
                answer.add("FizzBuzz");
            } else if (i % 3 == 0) {
                answer.add("Fizz");
            } else if (i % 5 == 0) {
                answer.add("Buzz");
            } else {
                answer.add(String.valueOf(i));
            }
        }

        return answer;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.fizzBuzz(3));  // [1, 2, Fizz]
        System.out.println(sol.fizzBuzz(15)); // [... 14, FizzBuzz]
    }
}
