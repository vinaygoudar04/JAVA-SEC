// Problem 10: Convert Binary Number in a Linked List to Integer
// LeetCode: https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/
// Difficulty: Easy | Concepts: number conversion
// Approach: Walk the list; for each bit do result = result * 2 + bit (same idea as building a number digit by digit).
// Time: O(n) | Space: O(1)
//
// Run locally: javac ConvertBinaryNumberInALinkedListToInteger.java && java Solution

/*
 * NOTE: LeetCode already defines ListNode for you.
 * When submitting, copy ONLY the Solution class (not ListNode or main).
 */
class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }
}

class Solution {
    public int getDecimalValue(ListNode head) {
        int result = 0;
        ListNode current = head;

        while (current != null) {
            result = result * 2 + current.val;
            current = current.next;
        }

        return result;
    }

    public static void main(String[] args) {
        // Build 1 -> 0 -> 1
        ListNode head = new ListNode(1);
        head.next = new ListNode(0);
        head.next.next = new ListNode(1);

        Solution sol = new Solution();
        System.out.println(sol.getDecimalValue(head));             // 5
        System.out.println(sol.getDecimalValue(new ListNode(0)));  // 0
    }
}
