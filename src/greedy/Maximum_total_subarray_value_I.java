/*
Maximum Total Subarray Value I

You are given an integer array nums of length n and an integer k.

You need to choose exactly k non-empty subarrays nums[l..r] of nums. Subarrays may overlap, and the exact same subarray (same l and r) can be chosen more than once.

The value of a subarray nums[l..r] is defined as: max(nums[l..r]) - min(nums[l..r]).

The total value is the sum of the values of all chosen subarrays.

Return the maximum possible total value you can achieve.

https://leetcode.com/problems/maximum-total-subarray-value-i/description/
*/

public long maxTotalValue(int[] nums, int k) {
    int max=0, min=1_000_000_000;
    for(int n:nums) {
        max=Math.max(max, n);
        min=Math.min(min, n);
    }
    return (long)k*(max-min);
}

void main() {
    int[] nums = new int[]{1, 3, 2};
    int k = 2;
    IO.println(maxTotalValue(nums, k));
}