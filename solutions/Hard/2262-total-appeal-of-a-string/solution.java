// ──────────────────────────────────────────────────
// Problem  : 2262. Total Appeal of A String
// Difficulty: Hard
// Tags     : Hash Table, String, Dynamic Programming
// Link     : https://leetcode.com/problems/total-appeal-of-a-string/
// Runtime  : 6 ms (beats 97%)
// Memory   : 46232000 (beats 76%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);

        long total = 0;
        long cur = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            cur += i - last[c];
            last[c] = i;
            total += cur;
        }

        return total;
    }
}