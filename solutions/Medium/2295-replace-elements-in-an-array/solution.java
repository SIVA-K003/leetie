// ──────────────────────────────────────────────────
// Problem  : 2295. Replace Elements in an Array
// Difficulty: Medium
// Tags     : Array, Hash Table, Simulation
// Link     : https://leetcode.com/problems/replace-elements-in-an-array/
// Runtime  : 34 ms (beats 93%)
// Memory   : 142632000 (beats 46%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> indexMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            indexMap.put(nums[i], i);
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = indexMap.remove(oldVal);
            nums[idx] = newVal;
            indexMap.put(newVal, idx);
        }

        return nums;
    }
}