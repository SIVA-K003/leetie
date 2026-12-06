// ──────────────────────────────────────────────────
// Problem  : 2097. Valid Arrangement of Pairs
// Difficulty: Hard
// Tags     : Array, Depth-First Search, Graph Theory, Eulerian Circuit, Eulerian Path, Semi-Eulerian Graph
// Link     : https://leetcode.com/problems/valid-arrangement-of-pairs/
// Runtime  : 204 ms (beats 36%)
// Memory   : 275328000 (beats 39%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.*;

class Solution {
    private final Map<Integer, Deque<Integer>> adj = new HashMap<>();
    private final List<int[]> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> outDegree = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }

        int start = pairs[0][0];
        for (int u : outDegree.keySet()) {
            int out = outDegree.get(u);
            int in = inDegree.getOrDefault(u, 0);
            if (out - in == 1) {
                start = u;
                break;
            }
        }

        dfs(start);
        Collections.reverse(path);
        return path.toArray(new int[path.size()][2]);
    }

    private void dfs(int u) {
        Deque<Integer> nextNodes = adj.get(u);
        while (nextNodes != null && !nextNodes.isEmpty()) {
            int v = nextNodes.removeFirst();
            dfs(v);
            path.add(new int[]{u, v});
        }
    }
}