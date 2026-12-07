// ──────────────────────────────────────────────────
// Problem  : 2086. Minimum Number of Food Buckets to Feed the Hamsters
// Difficulty: Medium
// Tags     : String, Dynamic Programming, Greedy
// Link     : https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
// Runtime  : 5 ms (beats 87%)
// Memory   : 45804000 (beats 93%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    ans++;
                    i += 2;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    ans++;
                } else {
                    return -1;
                }
            }
        }

        return ans;
    }
}