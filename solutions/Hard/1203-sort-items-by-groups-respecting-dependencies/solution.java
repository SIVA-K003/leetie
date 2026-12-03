// ──────────────────────────────────────────────────
// Problem  : 1203. Sort Items by Groups Respecting Dependencies
// Difficulty: Hard
// Tags     : Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Directed Acyclic Graph
// Link     : https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/
// Runtime  : 35 ms (beats 45%)
// Memory   : 69464000 (beats 71%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        int[] itemGroup = new int[n];
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                itemGroup[i] = nextGroupId++;
            } else {
                itemGroup[i] = group[i];
            }
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[nextGroupId];
        for (int g = 0; g < nextGroupId; g++) {
            groupGraph.add(new ArrayList<>());
        }

        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int curr = 0; curr < n; curr++) {
            int currGroup = itemGroup[curr];
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                int prevGroup = itemGroup[prev];
                if (prevGroup != currGroup) {
                    groupGraph.get(prevGroup).add(currGroup);
                    groupIndegree[currGroup]++;
                }
            }
        }

        List<Integer> sortedGroups = topoSort(groupGraph, groupIndegree, nextGroupId);
        if (sortedGroups.size() < nextGroupId) {
            return new int[0];
        }

        List<Integer> sortedItems = topoSort(itemGraph, itemIndegree, n);
        if (sortedItems.size() < n) {
            return new int[0];
        }

        Map<Integer, List<Integer>> groupedItems = new HashMap<>();
        for (int item : sortedItems) {
            groupedItems.computeIfAbsent(itemGroup[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            List<Integer> members = groupedItems.get(g);
            if (members != null) {
                for (int item : members) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree, int totalNodes) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < totalNodes; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }
}