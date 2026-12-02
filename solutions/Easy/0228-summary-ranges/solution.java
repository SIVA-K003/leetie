// ──────────────────────────────────────────────────
// Problem  : 228. Summary Ranges
// Difficulty: Easy
// Tags     : Array
// Link     : https://leetcode.com/problems/summary-ranges/
// Runtime  : 2 ms (beats 94%)
// Memory   : 42492000 (beats 79%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        if (nums == null || nums.length == 0) {
            return result;
        }

        int start = nums[0];

        for (int i = 1; i < nums.length; i++) {
            // Use long subtraction to prevent int overflow near Integer.MIN_VALUE / MAX_VALUE
            if ((long) nums[i] - (long) nums[i - 1] != 1L) {
                result.add(formatRange(start, nums[i - 1]));
                start = nums[i];
            }
        }

        result.add(formatRange(start, nums[nums.length - 1]));
        return result;
    }

    private String formatRange(int start, int end) {
        return start == end ? String.valueOf(start) : start + "->" + end;
    }
}