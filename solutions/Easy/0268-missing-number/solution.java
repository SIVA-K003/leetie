// ──────────────────────────────────────────────────
// Problem  : 268. Missing Number
// Difficulty: Easy
// Tags     : Array, Hash Table, Math, Binary Search, Bit Manipulation, Sorting
// Link     : https://leetcode.com/problems/missing-number/
// Runtime  : 0 ms (beats 100%)
// Memory   : 47040000 (beats 37%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int num : nums) {
            actualSum += num;
        }

        return expectedSum - actualSum;
    }
}