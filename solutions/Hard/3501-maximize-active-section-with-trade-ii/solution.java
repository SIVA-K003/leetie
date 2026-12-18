// ──────────────────────────────────────────────────
// Problem  : 3501. Maximize Active Section with Trade II
// Difficulty: Hard
// Tags     : Array, String, Binary Search, Segment Tree
// Link     : https://leetcode.com/problems/maximize-active-section-with-trade-ii/
// Runtime  : 42 ms (beats 98%)
// Memory   : 269668000 (beats 79%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public List<Integer> maxActiveSectionsAfterTrade(String s, int[][] queries) {
        int n = s.length();
        int totalOnes = 0;

        // 1. Compress s into alternating segments of '0's and '1's
        int[] segId = new int[n];
        int[] segStart = new int[n];
        int[] segEnd = new int[n];
        int[] segLen = new int[n];
        boolean[] isOne = new boolean[n];

        int m = 0;
        for (int i = 0; i < n; ) {
            char c = s.charAt(i);
            int j = i;
            while (j < n && s.charAt(j) == c) {
                segId[j] = m;
                j++;
            }
            segStart[m] = i;
            segEnd[m] = j - 1;
            segLen[m] = j - i;
            isOne[m] = (c == '1');
            if (isOne[m]) {
                totalOnes += segLen[m];
            }
            m++;
            i = j;
        }

        // 2. Build gain array for each '1'-segment: len(left '0') + len(right '0')
        int[] gain = new int[m];
        for (int k = 1; k < m - 1; k++) {
            if (isOne[k]) {
                gain[k] = segLen[k - 1] + segLen[k + 1];
            }
        }

        // 3. Build Sparse Table for O(1) range maximum queries on gain[]
        int LOG = 1;
        while ((1 << LOG) <= m) LOG++;
        int[][] st = new int[LOG][m];
        System.arraycopy(gain, 0, st[0], 0, m);

        for (int j = 1; j < LOG; j++) {
            int step = 1 << (j - 1);
            for (int i = 0; i + (1 << j) <= m; i++) {
                st[j][i] = Math.max(st[j - 1][i], st[j - 1][i + step]);
            }
        }

        int[] log2 = new int[m + 1];
        for (int i = 2; i <= m; i++) {
            log2[i] = log2[i >> 1] + 1;
        }

        // 4. Answer each query
        List<Integer> ans = new ArrayList<>(queries.length);
        for (int[] q : queries) {
            int l = q[0], r = q[1];
            int L = segId[l], R = segId[r];

            // Need at least 3 segments (0, 1, 0) inside [l, r]
            if (R - L < 2) {
                ans.add(totalOnes);
                continue;
            }

            int maxGain = 0;

            // Interior '1'-segments whose adjacent '0'-segments are fully inside [l, r]
            int ql = L + 2;
            int qr = R - 2;
            if (ql <= qr) {
                int j = log2[qr - ql + 1];
                maxGain = Math.max(st[j][ql], st[j][qr - (1 << j) + 1]);
            }

            // Boundary check 1: segment L + 1
            if (L + 1 < R && isOne[L + 1]) {
                int leftLen = Math.min(segEnd[L], r) - Math.max(segStart[L], l) + 1;
                int rightLen = Math.min(segEnd[L + 2], r) - Math.max(segStart[L + 2], l) + 1;
                maxGain = Math.max(maxGain, leftLen + rightLen);
            }

            // Boundary check 2: segment R - 1
            if (R - 1 > L && isOne[R - 1]) {
                int leftLen = Math.min(segEnd[R - 2], r) - Math.max(segStart[R - 2], l) + 1;
                int rightLen = Math.min(segEnd[R], r) - Math.max(segStart[R], l) + 1;
                maxGain = Math.max(maxGain, leftLen + rightLen);
            }

            ans.add(totalOnes + maxGain);
        }

        return ans;
    }
}