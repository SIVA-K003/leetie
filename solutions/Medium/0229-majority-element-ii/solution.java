// ──────────────────────────────────────────────────
// Problem  : 229. Majority Element II
// Difficulty: Medium
// Tags     : Array, Hash Table, Sorting, Counting, Boyer–Moore Majority Vote Algorithm
// Link     : https://leetcode.com/problems/majority-element-ii/
// Runtime  : 4 ms (beats 54%)
// Memory   : 52020000 (beats 61%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Integer candidate1 = null;
        Integer candidate2 = null;
        int count1 = 0;
        int count2 = 0;

        // Pass 1: Find up to two potential candidates
        for (int num : nums) {
            if (candidate1 != null && candidate1 == num) {
                count1++;
            } else if (candidate2 != null && candidate2 == num) {
                count2++;
            } else if (count1 == 0) {
                candidate1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                candidate2 = num;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        // Pass 2: Verify actual frequencies exceed floor(n / 3)
        int freq1 = 0;
        int freq2 = 0;
        for (int num : nums) {
            if (candidate1 != null && num == candidate1) {
                freq1++;
            } else if (candidate2 != null && num == candidate2) {
                freq2++;
            }
        }

        List<Integer> result = new ArrayList<>();
        int threshold = nums.length / 3;
        if (candidate1 != null && freq1 > threshold) {
            result.add(candidate1);
        }
        if (candidate2 != null && freq2 > threshold) {
            result.add(candidate2);
        }

        return result;
    }
}