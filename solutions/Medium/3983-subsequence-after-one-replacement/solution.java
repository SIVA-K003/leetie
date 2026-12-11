// ──────────────────────────────────────────────────
// Problem  : 3983. Subsequence After One Replacement
// Difficulty: Medium
// Tags     : Two Pointers, String
// Link     : https://leetcode.com/problems/subsequence-after-one-replacement/
// Runtime  : 19 ms (beats 41%)
// Memory   : 48224000 (beats 6%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }
        
        // pref[i] = earliest index in t matching s[0..i]
        int[] pref = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            pref[i] = j;
            if (j < m) {
                j++;
            }
        }
        
        // Already a subsequence without any replacement
        if (pref[n - 1] < m) {
            return true;
        }
        
        // suff[i] = latest index in t matching s[i..n-1]
        int[] suff = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            suff[i] = j;
            if (j >= 0) {
                j--;
            }
        }
        
        // Try replacing character at index i
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : pref[i - 1];
            int right = (i == n - 1) ? m : suff[i + 1];
            
            // Check if prefix and suffix both matched and leave at least 1 gap in t
            if (left < m && right >= 0 && left + 1 < right) {
                return true;
            }
        }
        
        return false;
    }
}