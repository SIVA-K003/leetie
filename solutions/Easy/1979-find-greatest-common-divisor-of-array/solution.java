// ──────────────────────────────────────────────────
// Problem  : 1979. Find Greatest Common Divisor of Array
// Difficulty: Easy
// Tags     : Array, Math, Number Theory, Euclidean Algorithm, Greatest Common Divisor
// Link     : https://leetcode.com/problems/find-greatest-common-divisor-of-array/
// Runtime  : 0 ms (beats 100%)
// Memory   : 44644000 (beats 31%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int findGCD(int[] nums) {
        int minVal = nums[0];
        int maxVal = nums[0];

        for (int num : nums) {
            if (num < minVal) {
                minVal = num;
            }
            if (num > maxVal) {
                maxVal = num;
            }
        }

        return gcd(minVal, maxVal);
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}