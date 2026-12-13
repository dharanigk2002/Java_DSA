/*
Minimum Number of Operations to Make All Array Elements Equal to 1

You are given a 0-indexed array nums consisting of positive integers. You can do the following operation on the array any number of times:

Select an index i such that 0 <= i < n - 1 and replace either of nums[i] or nums[i+1] with their gcd value.
Return the minimum number of operations to make all elements of nums equal to 1. If it is impossible, return -1.

The gcd of two integers is the greatest common divisor of the two integers.

https://leetcode.com/problems/minimum-number-of-operations-to-make-all-array-elements-equal-to-1/description/
*/

private int gcd(int a, int b) {
    if(b==0)
        return a;
    if(a<b)
        return gcd(b, a);
    return gcd(b, a%b);
}

public int minOperations(int[] nums) {
    int n=nums.length, cnt1=0;
    for(int num:nums)
        if(num==1)
            cnt1++;
    if(cnt1>0)
        return n-cnt1;
    int min=Integer.MAX_VALUE;
    for(int i=0;i<n-1;i++) {
        int g=nums[i];
        for(int j=i+1;j<n;j++) {
            g=gcd(g, nums[j]);
            if(g==1)
                min=Math.min(min, j-i+n-1);
        }
    }
    return min==Integer.MAX_VALUE ? -1 : min;
}

void main() {
    int[] nums = new int[]{2, 6, 3, 4};
    IO.println(minOperations(nums));
}