/*
Maximum Product of Three Elements After One Replacement

You are given an integer array nums.

You must replace exactly one element in the array with any integer value in the range [-105, 105] (inclusive).

After performing this single replacement, determine the maximum possible product of any three elements at distinct indices from the modified array.

Return an integer denoting the maximum product achievable.

https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/description/
*/

public long maxProduct(int[] nums) {
    int result=1_000_00;
    int max=-result, sMax=-result;
    for(int n:nums)
        if(max<Math.abs(n)) {
            sMax=max;
            max=Math.abs(n);
        } else if(Math.abs(n)>sMax)
            sMax=Math.abs(n);
    return (long)result*max*sMax;
}

void main() {
    int[] nums = new int[]{-4, -2, -1, -3};
    IO.println(maxProduct(nums));
}
