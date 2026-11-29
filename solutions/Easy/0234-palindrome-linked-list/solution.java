// ──────────────────────────────────────────────────
// Problem  : 234. Palindrome Linked List
// Difficulty: Easy
// Tags     : Linked List, Two Pointers, Stack, Recursion
// Link     : https://leetcode.com/problems/palindrome-linked-list/
// Runtime  : 4 ms (beats 73%)
// Memory   : 96100000 (beats 33%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; }
 * }
 */
class Solution {
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }

        // 1. Find the middle of the linked list
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // For odd length, skip the exact middle node so secondHalf starts cleanly
        ListNode secondHalfStart = (fast != null) ? slow.next : slow;

        // 2. Reverse the second half in place
        ListNode secondHalf = reverseList(secondHalfStart);

        // 3. Compare first half and reversed second half
        ListNode firstHalf = head;
        ListNode secondPtr = secondHalf;
        boolean isPalin = true;
        while (secondPtr != null) {
            if (firstHalf.val != secondPtr.val) {
                isPalin = false;
                break;
            }
            firstHalf = firstHalf.next;
            secondPtr = secondPtr.next;
        }

        // 4. Restore the second half to leave the input list intact
        reverseList(secondHalf);

        return isPalin;
    }

    private ListNode reverseList(ListNode node) {
        ListNode prev = null;
        ListNode curr = node;
        while (curr != null) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }
        return prev;
    }
}