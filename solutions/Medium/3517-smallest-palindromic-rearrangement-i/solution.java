// ──────────────────────────────────────────────────
// Problem  : 3517. Smallest Palindromic Rearrangement I
// Difficulty: Medium
// Tags     : String, Sorting, Counting Sort
// Link     : https://leetcode.com/problems/smallest-palindromic-rearrangement-i/
// Runtime  : 30 ms (beats 68%)
// Memory   : 47600000 (beats 70%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public String smallestPalindrome(String s) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        StringBuilder half = new StringBuilder();
        char mid = 0;

        for (int c = 0; c < 26; c++) {
            if (freq[c] % 2 == 1) {
                mid = (char) ('a' + c);
            }
            int count = freq[c] / 2;
            for (int k = 0; k < count; k++) {
                half.append((char) ('a' + c));
            }
        }

        StringBuilder result = new StringBuilder(half);
        if (mid != 0) {
            result.append(mid);
        }
        result.append(half.reverse());
        return result.toString();
    }
}