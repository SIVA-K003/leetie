// ──────────────────────────────────────────────────
// Problem  : 167. Two Sum II - Input Array Is Sorted
// Difficulty: Medium
// Tags     : Array, Two Pointers, Binary Search
// Link     : https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
// Runtime  : 2 ms (beats 98%)
// Memory   : 47600000 (beats 96%)
// Language : java
// Copyright: (c) 2026 SIVA-K003. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum == target) {
                return new int[]{left + 1, right + 1};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[]{-1, -1};
    }
}