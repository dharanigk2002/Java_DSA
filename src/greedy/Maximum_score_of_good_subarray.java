/*
Maximum Score of a Good Subarray

You are given an array of integers nums (0-indexed) and an integer k.

The score of a subarray (i, j) is defined as min(nums[i], nums[i+1], ..., nums[j]) * (j - i + 1). A good subarray is a subarray where i <= k <= j.

Return the maximum possible score of a good subarray.

https://leetcode.com/problems/maximum-score-of-a-good-subarray/description/
*/

public int maximumScore(int[] nums, int k) {
    int max=nums[k], min=nums[k], n=nums.length;
    int left=k, right=k;
    while(left>0 || right<n-1) {
        if(left==0)
            right++;
        else if(right==n-1)
            left--;
        else if(nums[left-1]>nums[right+1])
            left--;
        else
            right++;
        min=Math.min(min, Math.min(nums[left], nums[right]));
        max=Math.max(max, min*(right-left+1));
    }
    return max;
}

void main() {
    int[] nums = new int[]{1, 4, 3, 7, 4, 5};
    int k = 3;
    IO.println(maximumScore(nums, k));
}