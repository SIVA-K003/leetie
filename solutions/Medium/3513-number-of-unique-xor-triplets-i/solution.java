// ──────────────────────────────────────────────────
// Problem  : 3513. Number of Unique XOR Triplets I
// Difficulty: Medium
// Tags     : Array, Math, Bit Manipulation
// Link     : https://leetcode.com/problems/number-of-unique-xor-triplets-i/
// Runtime  : 1 ms (beats 100%)
// Memory   : 124664000 (beats 89%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int uniqueXorTriplets(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }
        return Integer.highestOneBit(n) << 1;
    }
}