// ──────────────────────────────────────────────────
// Problem  : 3336. Find the Number of Subsequences With Equal GCD
// Difficulty: Hard
// Tags     : Array, Math, Dynamic Programming, Number Theory, Euclidean Algorithm, Greatest Common Divisor
// Link     : https://leetcode.com/problems/find-the-number-of-subsequences-with-equal-gcd/
// Runtime  : 420 ms (beats 50%)
// Memory   : 46924000 (beats 65%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    private static final int MOD = 1_000_000_007;
    private static final int MAX_VAL = 200;

    public int subsequencePairCount(int[] nums) {
        int[][] dp = new int[MAX_VAL + 1][MAX_VAL + 1];
        dp[0][0] = 1;

        for (int x : nums) {
            int[][] next = new int[MAX_VAL + 1][MAX_VAL + 1];
            for (int g1 = 0; g1 <= MAX_VAL; g1++) {
                System.arraycopy(dp[g1], 0, next[g1], 0, MAX_VAL + 1);
            }

            for (int g1 = 0; g1 <= MAX_VAL; g1++) {
                for (int g2 = 0; g2 <= MAX_VAL; g2++) {
                    int ways = dp[g1][g2];
                    if (ways == 0) continue;

                    // Put x into seq1
                    int ng1 = (g1 == 0) ? x : gcd(g1, x);
                    next[ng1][g2] = (next[ng1][g2] + ways) % MOD;

                    // Put x into seq2
                    int ng2 = (g2 == 0) ? x : gcd(g2, x);
                    next[g1][ng2] = (next[g1][ng2] + ways) % MOD;
                }
            }

            dp = next;
        }

        long ans = 0;
        for (int g = 1; g <= MAX_VAL; g++) {
            ans = (ans + dp[g][g]) % MOD;
        }
        return (int) ans;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}