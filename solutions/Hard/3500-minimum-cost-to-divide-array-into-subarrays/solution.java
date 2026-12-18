// ──────────────────────────────────────────────────
// Problem  : 3500. Minimum Cost to Divide Array Into Subarrays
// Difficulty: Hard
// Tags     : Array, Dynamic Programming, Prefix Sum, Li Chao Tree
// Link     : https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/
// Runtime  : 34 ms (beats 77%)
// Memory   : 46364000 (beats 92%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE / 4);
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            long suffixCostShift = 0;
            for (int j = i + 1; j <= n; j++) {
                 
                long firstSubarrayCost = (prefNum[j] + k) * (prefCost[j] - prefCost[i]);
               
                long shiftedRestCost = dp[j] + k * (prefCost[n] - prefCost[j]);
                long candidate = firstSubarrayCost + shiftedRestCost;
                if (candidate < dp[i]) {
                    dp[i] = candidate;
                }
            }
        }

        return dp[0];
    }
}