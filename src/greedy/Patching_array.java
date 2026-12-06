/*
Patching Array

Given a sorted integer array nums and an integer n, add/patch elements to the array such that any number in the range [1, n] inclusive can be formed by the sum of some elements in the array.

Return the minimum number of patches required.

https://leetcode.com/problems/patching-array/description/
*/
public int minPatches(int[] nums, int n) {
    long maxReach=0;
    int i=0, patch=0;
    while(maxReach<n) {
        if(i<nums.length && nums[i]<=maxReach+1) {
            maxReach+=nums[i];
            i++;
        } else {
            maxReach+=(maxReach+1);
            patch++;
        }
    }
    return patch;
}

void main() {
    int[] nums = new int[]{1, 5, 10};
    int n = 20;
    IO.println(minPatches(nums, n));
}