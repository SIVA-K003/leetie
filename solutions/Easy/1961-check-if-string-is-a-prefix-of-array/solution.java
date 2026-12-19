// ──────────────────────────────────────────────────
// Problem  : 1961. Check If String Is a Prefix of Array
// Difficulty: Easy
// Tags     : Array, Two Pointers, String
// Link     : https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
// Runtime  : 1 ms (beats 99%)
// Memory   : 43332000 (beats 47%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            sb.append(word);
            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }
            if (sb.length() > s.length()) {
                return false;
            }
        }
        return false;
    }
}