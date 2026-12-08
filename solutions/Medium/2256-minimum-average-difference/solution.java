// ──────────────────────────────────────────────────
// Problem  : 2256. Minimum Average Difference
// Difficulty: Medium
// Tags     : Array, Prefix Sum
// Link     : https://leetcode.com/problems/minimum-average-difference/
// Runtime  : 4 ms (beats 98%)
// Memory   : 92432000 (beats 43%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;
        int bestIndex = 0;

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];

            long leftAvg = prefixSum / (i + 1);
            long rightAvg = 0;
            int rightCount = n - i - 1;

            if (rightCount > 0) {
                long suffixSum = totalSum - prefixSum;
                rightAvg = suffixSum / rightCount;
            }

            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                bestIndex = i;
                if (minDiff == 0) {
                    return bestIndex;
                }
            }
        }

        return bestIndex;
    }
}