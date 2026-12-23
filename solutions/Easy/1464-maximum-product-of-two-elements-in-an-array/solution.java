// ──────────────────────────────────────────────────
// Problem  : 1464. Maximum Product of Two Elements in an Array
// Difficulty: Easy
// Tags     : Array, Sorting, Heap (Priority Queue)
// Link     : https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/
// Runtime  : 0 ms (beats 100%)
// Memory   : 43844000 (beats 79%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int maxProduct(int[] nums) {
        int max1 = 0; // largest element
        int max2 = 0; // second largest element

        for (int num : nums) {
            if (num >= max1) {
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max2 = num;
            }
        }

        return (max1 - 1) * (max2 - 1);
    }
}