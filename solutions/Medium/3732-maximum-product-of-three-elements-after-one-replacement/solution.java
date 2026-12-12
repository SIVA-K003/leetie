// ──────────────────────────────────────────────────
// Problem  : 3732. Maximum Product of Three Elements After One Replacement
// Difficulty: Medium
// Tags     : Array, Math, Greedy, Sorting
// Link     : https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/
// Runtime  : 6 ms (beats 73%)
// Memory   : 96604000 (beats 55%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0;
        long max2 = 0;

        for (int num : nums) {
            long val = Math.abs((long) num);
            if (val >= max1) {
                max2 = max1;
                max1 = val;
            } else if (val > max2) {
                max2 = val;
            }
        }

        return 100000L * max1 * max2;
    }
}