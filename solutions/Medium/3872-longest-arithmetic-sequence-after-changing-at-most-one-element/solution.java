// ──────────────────────────────────────────────────
// Problem  : 3872. Longest Arithmetic Sequence After Changing At Most One Element
// Difficulty: Medium
// Tags     : Array, Enumeration
// Link     : https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/
// Runtime  : 29 ms (beats 56%)
// Memory   : 161972000 (beats 66%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] L = new int[n];
        L[0] = 1;
        L[1] = 2;
        int ans = 2;

        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                L[i] = L[i - 1] + 1;
            } else {
                L[i] = 2;
            }
            ans = Math.max(ans, L[i]);
        }

        int[] R = new int[n];
        R[n - 1] = 1;
        R[n - 2] = 2;
        ans = Math.max(ans, R[n - 2]);

        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                R[i] = R[i + 1] + 1;
            } else {
                R[i] = 2;
            }
            ans = Math.max(ans, R[i]);
        }

        for (int i = 0; i < n; i++) {
            // Extend only left or only right by replacing nums[i]
            if (i > 0) {
                ans = Math.max(ans, L[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, R[i + 1] + 1);
            }

            // Bridge left and right neighbors around replaced index i
            if (i > 0 && i + 1 < n) {
                long diff = (long) nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    long d = diff / 2;
                    int leftLen = (i >= 2 && (long) nums[i - 1] - nums[i - 2] == d) ? L[i - 1] : 1;
                    int rightLen = (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) ? R[i + 1] : 1;
                    ans = Math.max(ans, leftLen + 1 + rightLen);
                }
            }
        }

        return ans;
    }
}