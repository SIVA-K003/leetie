// ──────────────────────────────────────────────────
// Problem  : 2076. Process Restricted Friend Requests
// Difficulty: Hard
// Tags     : Union-Find, Graph Theory
// Link     : https://leetcode.com/problems/process-restricted-friend-requests/
// Runtime  : 68 ms (beats 43%)
// Memory   : 46648000 (beats 59%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    private static class DSU {
        int[] parent;
        int[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void unionRoots(int r1, int r2) {
            if (r1 == r2) return;
            if (rank[r1] < rank[r2]) {
                parent[r1] = r2;
            } else if (rank[r1] > rank[r2]) {
                parent[r2] = r1;
            } else {
                parent[r2] = r1;
                rank[r1]++;
            }
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu = new DSU(n);
        boolean[] ans = new boolean[requests.length];

        for (int j = 0; j < requests.length; j++) {
            int rootU = dsu.find(requests[j][0]);
            int rootV = dsu.find(requests[j][1]);

            if (rootU == rootV) {
                ans[j] = true;
                continue;
            }

            boolean allowed = true;
            for (int[] res : restrictions) {
                int rootX = dsu.find(res[0]);
                int rootY = dsu.find(res[1]);

                boolean mergesRestricted =
                    (rootX == rootU && rootY == rootV) ||
                    (rootX == rootV && rootY == rootU);

                if (mergesRestricted) {
                    allowed = false;
                    break;
                }
            }

            if (allowed) {
                dsu.unionRoots(rootU, rootV);
            }
            ans[j] = allowed;
        }

        return ans;
    }
}