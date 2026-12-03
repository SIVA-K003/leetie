// ──────────────────────────────────────────────────
// Problem  : 388. Longest Absolute File Path
// Difficulty: Medium
// Tags     : String, Stack, Depth-First Search
// Link     : https://leetcode.com/problems/longest-absolute-file-path/
// Runtime  : 0 ms (beats 100%)
// Memory   : 42608000 (beats 29%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int lengthLongestPath(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String[] lines = input.split("\n");
        int[] pathLen = new int[lines.length + 1];
        int maxLen = 0;

        for (String line : lines) {
            int depth = 0;
            while (depth < line.length() && line.charAt(depth) == '\t') {
                depth++;
            }

            String name = line.substring(depth);
            int curLen = (depth > 0 ? pathLen[depth - 1] + 1 : 0) + name.length();
            pathLen[depth] = curLen;

            if (name.indexOf('.') != -1) {
                maxLen = Math.max(maxLen, curLen);
            }
        }

        return maxLen;
    }
}