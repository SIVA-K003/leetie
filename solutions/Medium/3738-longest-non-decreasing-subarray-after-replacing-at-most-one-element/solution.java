// ──────────────────────────────────────────────────
// Problem  : 3738. Longest Non-Decreasing Subarray After Replacing at Most One Element
// Difficulty: Medium
// Tags     : Array, Dynamic Programming
// Link     : https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/
// Runtime  : 17 ms (beats 57%)
// Memory   : 117036000 (beats 36%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] pref = new int[n];
        pref[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                pref[i] = pref[i - 1] + 1;
            } else {
                pref[i] = 1;
            }
        }

        int[] suff = new int[n];
        suff[n - 1] = 1;
        int ans = pref[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suff[i] = suff[i + 1] + 1;
            } else {
                suff[i] = 1;
            }
            ans = Math.max(ans, Math.max(pref[i], suff[i]));
        }

        for (int i = 0; i < n; i++) {
            int left = (i > 0) ? pref[i - 1] : 0;
            int right = (i + 1 < n) ? suff[i + 1] : 0;

            if (i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left + right + 1);
            }
            ans = Math.max(ans, Math.max(left + 1, right + 1));
        }

        return ans;
    }
}