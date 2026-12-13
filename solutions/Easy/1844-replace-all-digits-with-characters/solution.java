// ──────────────────────────────────────────────────
// Problem  : 1844. Replace All Digits with Characters
// Difficulty: Easy
// Tags     : String
// Link     : https://leetcode.com/problems/replace-all-digits-with-characters/
// Runtime  : 0 ms (beats 100%)
// Memory   : 42432000 (beats 51%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        for (int i = 1; i < chars.length; i += 2) {
            int offset = chars[i] - '0';
            chars[i] = (char) (chars[i - 1] + offset);
        }
        return new String(chars);
    }
}