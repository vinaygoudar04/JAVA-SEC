// Problem 18: Goal Parser Interpretation
// LeetCode: https://leetcode.com/problems/goal-parser-interpretation/
// Difficulty: Easy | Concepts: String replacement
// Approach: Read the command left to right: 'G' -> G, "()" -> o, "(al)" -> al.
// Time: O(n) | Space: O(n)
//
// Run locally: javac GoalParserInterpretation.java && java Solution

class Solution {
    public String interpret(String command) {
        String result = "";
        int i = 0;

        while (i < command.length()) {
            if (command.charAt(i) == 'G') {
                result += "G";
                i += 1;
            } else if (command.charAt(i + 1) == ')') {
                result += "o";   // "()"
                i += 2;
            } else {
                result += "al";  // "(al)"
                i += 4;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.interpret("G()(al)"));        // Goal
        System.out.println(sol.interpret("G()()()()(al)"));  // Gooooal
        System.out.println(sol.interpret("(al)G(al)()()G")); // alGalooG
    }
}
