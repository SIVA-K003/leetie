// ──────────────────────────────────────────────────
// Problem  : 3312. Sorted GCD Pair Queries
// Difficulty: Hard
// Tags     : Array, Hash Table, Math, Binary Search, Combinatorics, Counting, Number Theory, Prefix Sum, Euclidean Algorithm, Greatest Common Divisor
// Link     : https://leetcode.com/problems/sorted-gcd-pair-queries/
// Runtime  : 31 ms (beats 61%)
// Memory   : 102100000 (beats 45%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int[] gcdValues(int[] nums, long[] queries) {
        int maxVal = 0;
        for (int num : nums) {
            if (num > maxVal) {
                maxVal = num;
            }
        }

        long[] freq = new long[maxVal + 1];
        for (int num : nums) {
            freq[num]++;
        }

        long[] exactGcdCount = new long[maxVal + 1];
        for (int g = maxVal; g >= 1; g--) {
            long multiples = 0;
            for (int m = g; m <= maxVal; m += g) {
                multiples += freq[m];
            }
            long pairsWithMultipleOfG = multiples * (multiples - 1) / 2;
            long pairsWithStrictMultiple = 0;
            for (int m = 2 * g; m <= maxVal; m += g) {
                pairsWithStrictMultiple += exactGcdCount[m];
            }
            exactGcdCount[g] = pairsWithMultipleOfG - pairsWithStrictMultiple;
        }

        long[] prefix = new long[maxVal + 1];
        for (int g = 1; g <= maxVal; g++) {
            prefix[g] = prefix[g - 1] + exactGcdCount[g];
        }

        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            long target = queries[i];
            int low = 1;
            int high = maxVal;
            while (low < high) {
                int mid = low + (high - low) / 2;
                if (prefix[mid] > target) {
                    high = mid;
                } else {
                    low = mid + 1;
                }
            }
            ans[i] = low;
        }
        return ans;
    }
}