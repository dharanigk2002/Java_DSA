/*
Minimum Replacements to Sort the Array

You are given a 0-indexed integer array nums. In one operation you can replace any element of the array with any two elements that sum to it.

For example, consider nums = [5,6,7]. In one operation, we can replace nums[1] with 2 and 4 and convert nums to [5,2,4,7].
Return the minimum number of operations to make an array that is sorted in non-decreasing order.

https://leetcode.com/problems/minimum-replacements-to-sort-the-array/description/
*/

public long minimumReplacement(int[] nums) {
    long result=0;
    for(int i=nums.length-2;i>=0;i--) {
        if(nums[i]<=nums[i+1])
            continue;
        int parts=nums[i]/nums[i+1];
        if(nums[i]%nums[i+1]!=0)
            parts++;
        result+=(parts-1);
        nums[i]/=parts;
    }
    return result;
}

void main() {
    int[] nums = new int[]{3, 9, 3};
    IO.println(minimumReplacement(nums));
}