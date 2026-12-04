// ──────────────────────────────────────────────────
// Problem  : 274. H-Index
// Difficulty: Medium
// Tags     : Array, Sorting, Counting Sort
// Link     : https://leetcode.com/problems/h-index/
// Runtime  : 4 ms (beats 70%)
// Memory   : 43068000 (beats 55%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.Arrays;

class Solution {
    public int hIndex(int[] citations) {
        Arrays.sort(citations);
        int n = citations.length;
        int h = 0;

        for (int i = n - 1; i >= 0; i--) {
            int papersWithAtLeast = n - i;
            if (citations[i] >= papersWithAtLeast) {
                h = papersWithAtLeast;
            } else {
                break;
            }
        }

        return h;
    }
}