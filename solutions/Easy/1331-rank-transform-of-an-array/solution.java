// ──────────────────────────────────────────────────
// Problem  : 1331. Rank Transform of an Array
// Difficulty: Easy
// Tags     : Array, Hash Table, Sorting
// Link     : https://leetcode.com/problems/rank-transform-of-an-array/
// Runtime  : 32 ms (beats 51%)
// Memory   : 76060000 (beats 41%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int n = arr.length;
        if (n == 0) {
            return new int[0];
        }

        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        Map<Integer, Integer> rankMap = new HashMap<>();
        int rank = 1;
        rankMap.put(sorted[0], rank);

        for (int i = 1; i < n; i++) {
            if (sorted[i] != sorted[i - 1]) {
                rank++;
                rankMap.put(sorted[i], rank);
            }
        }

        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = rankMap.get(arr[i]);
        }

        return result;
    }
}