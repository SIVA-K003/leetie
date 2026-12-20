// ──────────────────────────────────────────────────
// Problem  : 2104. Sum of Subarray Ranges
// Difficulty: Medium
// Tags     : Array, Stack, Monotonic Stack
// Link     : https://leetcode.com/problems/sum-of-subarray-ranges/
// Runtime  : 22 ms (beats 52%)
// Memory   : 45812000 (beats 60%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        return sumSubarrayMax(nums, n) - sumSubarrayMin(nums, n);
    }

    private long sumSubarrayMax(int[] nums, int n) {
        Deque<Integer> stack = new ArrayDeque<>();
        long total = 0;

        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MAX_VALUE : nums[i];
            while (!stack.isEmpty() && nums[stack.peek()] <= curr) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                long count = (long) (mid - left) * (i - mid);
                total += count * nums[mid];
            }
            stack.push(i);
        }
        return total;
    }

    private long sumSubarrayMin(int[] nums, int n) {
        Deque<Integer> stack = new ArrayDeque<>();
        long total = 0;

        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MIN_VALUE : nums[i];
            while (!stack.isEmpty() && nums[stack.peek()] >= curr) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                long count = (long) (mid - left) * (i - mid);
                total += count * nums[mid];
            }
            stack.push(i);
        }
        return total;
    }
}