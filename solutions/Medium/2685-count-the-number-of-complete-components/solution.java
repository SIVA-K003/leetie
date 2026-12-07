// ──────────────────────────────────────────────────
// Problem  : 2685. Count the Number of Complete Components
// Difficulty: Medium
// Tags     : Depth-First Search, Breadth-First Search, Union-Find, Graph Theory
// Link     : https://leetcode.com/problems/count-the-number-of-complete-components/
// Runtime  : 14 ms (beats 53%)
// Memory   : 47400000 (beats 32%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int countCompleteComponents(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        boolean[] visited = new boolean[n];
        int completeCount = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                int[] stats = new int[2]; // [nodeCount, degreeSum]
                dfs(i, adj, visited, stats);

                int m = stats[0];
                int degreeSum = stats[1];
                if (m * (m - 1) == degreeSum) {
                    completeCount++;
                }
            }
        }

        return completeCount;
    }

    private void dfs(int u, List<List<Integer>> adj, boolean[] visited, int[] stats) {
        visited[u] = true;
        stats[0]++;
        stats[1] += adj.get(u).size();

        for (int v : adj.get(u)) {
            if (!visited[v]) {
                dfs(v, adj, visited, stats);
            }
        }
    }
}