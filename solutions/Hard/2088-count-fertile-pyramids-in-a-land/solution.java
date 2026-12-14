// ──────────────────────────────────────────────────
// Problem  : 2088. Count Fertile Pyramids in a Land
// Difficulty: Hard
// Tags     : Array, Dynamic Programming, Matrix
// Link     : https://leetcode.com/problems/count-fertile-pyramids-in-a-land/
// Runtime  : 15 ms (beats 32%)
// Memory   : 69120000 (beats 11%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Normal pyramids (apex at top, expanding downward)
        int[][] dp = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    int downLeft = (r + 1 < m && c - 1 >= 0) ? dp[r + 1][c - 1] : 0;
                    int down = (r + 1 < m) ? dp[r + 1][c] : 0;
                    int downRight = (r + 1 < m && c + 1 < n) ? dp[r + 1][c + 1] : 0;
                    dp[r][c] = 1 + Math.min(downLeft, Math.min(down, downRight));
                    if (dp[r][c] > 1) {
                        total += dp[r][c] - 1;
                    }
                }
            }
        }

        // 2. Inverse pyramids (apex at bottom, expanding upward)
        int[][] inv = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    int upLeft = (r - 1 >= 0 && c - 1 >= 0) ? inv[r - 1][c - 1] : 0;
                    int up = (r - 1 >= 0) ? inv[r - 1][c] : 0;
                    int upRight = (r - 1 >= 0 && c + 1 < n) ? inv[r - 1][c + 1] : 0;
                    inv[r][c] = 1 + Math.min(upLeft, Math.min(up, upRight));
                    if (inv[r][c] > 1) {
                        total += inv[r][c] - 1;
                    }
                }
            }
        }

        return total;
    }
}