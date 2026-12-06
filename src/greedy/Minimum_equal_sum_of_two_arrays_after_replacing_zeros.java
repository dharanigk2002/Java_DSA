/*
Minimum Equal Sum of Two Arrays After Replacing Zeros

You are given two arrays nums1 and nums2 consisting of positive integers.

You have to replace all the 0's in both arrays with strictly positive integers such that the sum of elements of both arrays becomes equal.

Return the minimum equal sum you can obtain, or -1 if it is impossible.

https://leetcode.com/problems/minimum-equal-sum-of-two-arrays-after-replacing-zeros/description/
*/

public long minSum(int[] nums1, int[] nums2) {
    long z1=0, z2=0, s1=0, s2=0;
    int n1=nums1.length, n2=nums2.length;
    for(int i=0;i<n1;i++) {
        if(nums1[i]==0) {
            s1++;
            z1++;
            continue;
        }
        s1+=nums1[i];
    }
    for(int i=0;i<n2;i++) {
        if(nums2[i]==0) {
            s2++;
            z2++;
            continue;
        }
        s2+=nums2[i];
    }
    if(s1<s2 && z1==0 || s2<s1 && z2==0)
        return -1;
    return Math.max(s1, s2);
}

void main() {
    int[] nums1 = new int[]{3, 2, 0, 1, 0};
    int[] nums2 = new int[]{6, 5, 0};
    IO.println(minSum(nums1, nums2));
}