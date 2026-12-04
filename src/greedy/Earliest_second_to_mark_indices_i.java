/*
Earliest Second to Mark Indices I

You are given two 1-indexed integer arrays, nums and, changeIndices, having lengths n and m, respectively.

Initially, all indices in nums are unmarked. Your task is to mark all indices in nums.

In each second, s, in order from 1 to m (inclusive), you can perform one of the following operations:

Choose an index i in the range [1, n] and decrement nums[i] by 1.
If nums[changeIndices[s]] is equal to 0, mark the index changeIndices[s].
Do nothing.
Return an integer denoting the earliest second in the range [1, m] when all indices in nums can be marked by choosing operations optimally, or -1 if it is impossible.

https://leetcode.com/problems/earliest-second-to-mark-indices-i/description/
*/

private final boolean check(int n, int[] nums, int[] changes, int k) {
    int[] last=new int[n+1];
    for(int i=0;i<k;i++)
        last[changes[i]]=i;
    int marked=0, decrement=0;
    for(int i=0;i<k;i++) {
        if(last[changes[i]]==i) {
            if(decrement<nums[changes[i]-1])
                return false;
            decrement-=nums[changes[i]-1];
            marked++;
        } else
            decrement++;
    }
    return marked==n;
}

public int earliestSecondToMarkIndices(int[] nums, int[] changeIndices) {
    int n=nums.length, m=changeIndices.length;
    int ans=-1, low=1, high=m;
    while(low<=high) {
        int mid=low+(high-low)/2;
        if(check(n, nums, changeIndices, mid)) {
            ans=mid;
            high=mid-1;
        } else
            low=mid+1;
    }
    return ans;
}

void main() {
    int[] nums = new int[]{1, 3};
    int[] changeIndices = new int[]{1, 1, 1, 2, 1, 1, 1};
    IO.println(earliestSecondToMarkIndices(nums, changeIndices));
}