/*
Minimum Sum of Squared Difference

You are given two positive 0-indexed integer arrays nums1 and nums2, both of length n.

The sum of squared difference of arrays nums1 and nums2 is defined as the sum of (nums1[i] - nums2[i])2 for each 0 <= i < n.

You are also given two non-negative integers k1 and k2. You can modify any of the elements of nums1 by +1 or -1 at most k1 times. Similarly, you can modify any of the elements of nums2 by +1 or -1 at most k2 times.

Return the minimum sum of squared difference after modifying array nums1 at most k1 times and modifying array nums2 at most k2 times.

Note: You are allowed to modify the array elements to become negative integers.

https://leetcode.com/problems/minimum-sum-of-squared-difference/description/
*/

private static final int MAX=1_000_00;
public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
    long k=(long)k1+k2;
    int n=nums1.length;
    int[] count=new int[MAX+1];
    for(int i=0;i<n;i++)
        count[Math.abs(nums1[i]-nums2[i])]++;
    for(int i=MAX;i>0 && k>0;i--)
        if(count[i]>0) {
            long countDiff=Math.min(count[i], k);
            k-=countDiff;
            count[i]-=countDiff;
            count[i-1]+=countDiff;
        }
    long sum=0;
    for(int i=1;i<=MAX;i++)
        sum+=(long)i*i*count[i];
    return sum;
}

void main() {
    int[] nums1 = new int[]{1, 4, 10, 12};
    int[] nums2 = new int[]{5, 8, 6, 9};
    int k1 = 1;
    int k2 = 1;
    IO.println(minSumSquareDiff(nums1, nums2, k1, k2));
}