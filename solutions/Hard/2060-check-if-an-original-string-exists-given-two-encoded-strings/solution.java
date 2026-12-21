// ──────────────────────────────────────────────────
// Problem  : 2060. Check if an Original String Exists Given Two Encoded Strings
// Difficulty: Hard
// Tags     : String, Dynamic Programming
// Link     : https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/
// Runtime  : 163 ms (beats 64%)
// Memory   : 55628000 (beats 93%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.HashMap;
import java.util.Map;

class Solution {
    private String s1, s2;
    private int n1, n2;
    private Map<Integer, Boolean> memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        this.memo = new HashMap<>();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }

        int key = encode(i, j, diff);
        Boolean cached = memo.get(key);
        if (cached != null) {
            return cached;
        }

        boolean res = false;

        if (diff > 0) {
            // s1 is ahead by `diff` characters; advance s2
            if (j < n2) {
                char c2 = s2.charAt(j);
                if (Character.isDigit(c2)) {
                    res = expandDigits(i, j, diff, false);
                } else {
                    res = dfs(i, j + 1, diff - 1);
                }
            }
        } else if (diff < 0) {
            // s2 is ahead by `-diff` characters; advance s1
            if (i < n1) {
                char c1 = s1.charAt(i);
                if (Character.isDigit(c1)) {
                    res = expandDigits(i, j, diff, true);
                } else {
                    res = dfs(i + 1, j, diff + 1);
                }
            }
        } else {
            // diff == 0: aligned
            if (i < n1 && j < n2) {
                char c1 = s1.charAt(i);
                char c2 = s2.charAt(j);
                if (!Character.isDigit(c1) && !Character.isDigit(c2)) {
                    res = (c1 == c2) && dfs(i + 1, j + 1, 0);
                } else if (Character.isDigit(c1) && Character.isDigit(c2)) {
                    res = expandDigits(i, j, 0, true) || expandDigits(i, j, 0, false);
                } else if (Character.isDigit(c1)) {
                    res = expandDigits(i, j, 0, true);
                } else {
                    res = expandDigits(i, j, 0, false);
                }
            }
        }

        memo.put(key, res);
        return res;
    }

    // Expands all ways to split a contiguous digit run starting at `idx` (in s1 if fromS1, else s2).
    private boolean expandDigits(int i, int j, int diff, boolean fromS1) {
        String s = fromS1 ? s1 : s2;
        int n = fromS1 ? n1 : n2;
        int start = fromS1 ? i : j;

        int end = start;
        while (end < n && Character.isDigit(s.charAt(end))) {
            end++;
        }

        // Substring s[start..end) has length <= 3 (per problem constraint)
        for (int splitEnd = start + 1; splitEnd <= end; splitEnd++) {
            int val = Integer.parseInt(s.substring(start, splitEnd));
            // Also try splitting the remaining digits inside this run via recursion
            if (fromS1) {
                if (dfs(splitEnd, j, diff + val)) return true;
            } else {
                if (dfs(i, splitEnd, diff - val)) return true;
            }
        }
        return false;
    }

    private int encode(int i, int j, int diff) {
        return ((i * 45 + j) * 2005) + (diff + 1002);
    }
}