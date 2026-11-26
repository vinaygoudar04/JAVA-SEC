// Problem 19: Defanging an IP Address
// LeetCode: https://leetcode.com/problems/defanging-an-ip-address/
// Difficulty: Easy | Concepts: String replacement
// Approach: Copy each character, writing "[.]" whenever you see a '.'.
// Time: O(n) | Space: O(n)
//
// Run locally: javac DefangingAnIPAddress.java && java Solution

class Solution {
    public String defangIPaddr(String address) {
        String result = "";

        for (int i = 0; i < address.length(); i++) {
            char c = address.charAt(i);

            if (c == '.') {
                result += "[.]";
            } else {
                result += c;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.defangIPaddr("1.1.1.1"));     // 1[.]1[.]1[.]1
        System.out.println(sol.defangIPaddr("255.100.50.0")); // 255[.]100[.]50[.]0
    }
}
