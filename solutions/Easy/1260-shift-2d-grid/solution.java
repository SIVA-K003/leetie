// ──────────────────────────────────────────────────
// Problem  : 1260. Shift 2D Grid
// Difficulty: Easy
// Tags     : Array, Matrix, Simulation
// Link     : https://leetcode.com/problems/shift-2d-grid/
// Runtime  : 8 ms (beats 34%)
// Memory   : 46668000 (beats 67%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.*;

class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        int total = m * n;
        int shift = k % total;

        List<List<Integer>> ans = new ArrayList<>(m);
        for (int i = 0; i < m; i++) {
            List<Integer> row = new ArrayList<>(Collections.nCopies(n, 0));
            ans.add(row);
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int flatIdx = i * n + j;
                int newFlat = (flatIdx + shift) % total;
                int newRow = newFlat / n;
                int newCol = newFlat % n;
                ans.get(newRow).set(newCol, grid[i][j]);
            }
        }

        return ans;
    }
}