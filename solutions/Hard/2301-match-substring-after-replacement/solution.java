// ──────────────────────────────────────────────────
// Problem  : 2301. Match Substring After Replacement
// Difficulty: Hard
// Tags     : Array, Hash Table, String, String Matching
// Link     : https://leetcode.com/problems/match-substring-after-replacement/
// Runtime  : 121 ms (beats 50%)
// Memory   : 45740000 (beats 100%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        boolean[][] allowed = new boolean[128][128];
        for (int c = 0; c < 128; c++) {
            allowed[c][c] = true;
        }
        for (char[] pair : mappings) {
            allowed[pair[0]][pair[1]] = true;
        }

        for (int i = 0; i <= n - m; i++) {
            boolean matches = true;
            for (int j = 0; j < m; j++) {
                char subChar = sub.charAt(j);
                char sChar = s.charAt(i + j);
                if (!allowed[subChar][sChar]) {
                    matches = false;
                    break;
                }
            }
            if (matches) {
                return true;
            }
        }

        return false;
    }
}