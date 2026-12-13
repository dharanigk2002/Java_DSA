/*
Maximum Number of Distinct Elements After Operations

You are given an integer array nums and an integer k.

You are allowed to perform the following operation on each element of the array at most once:

Add an integer in the range [-k, k] to the element.
Return the maximum possible number of distinct elements in nums after performing the operations.

https://leetcode.com/problems/maximum-number-of-distinct-elements-after-operations/description/
*/

public int maxDistinctElements(int[] nums, int k) {
    int cnt=0, prev=Integer.MIN_VALUE;
    Arrays.sort(nums);
    for(int n=nums.length, i=0;i<n;i++) {
        int curr=Math.max(prev+1, nums[i]-k);
        if(curr<=nums[i]+k) {
            prev=nums[i]=curr;
            cnt++;
        }
    }
    return cnt;
}

void main() {
    int[] nums = new int[]{1, 2, 2, 3, 3, 4};
    int k = 2;
    IO.println(maxDistinctElements(nums, k));
}