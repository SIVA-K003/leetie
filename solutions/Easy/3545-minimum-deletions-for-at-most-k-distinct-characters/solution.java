// ──────────────────────────────────────────────────
// Problem  : 3545. Minimum Deletions for At Most K Distinct Characters
// Difficulty: Easy
// Tags     : Hash Table, String, Greedy, Sorting, Counting
// Link     : https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/
// Runtime  : 11 ms (beats 6%)
// Memory   : 44248000 (beats 6%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int[] counts = Arrays.stream(freq).filter(c -> c > 0).toArray();
        int extra = counts.length - k;
        if (extra <= 0) {
            return 0;
        }

        Arrays.sort(counts);
        int deletions = 0;
        for (int i = 0; i < extra; i++) {
            deletions += counts[i];
        }
        return deletions;
    }
}