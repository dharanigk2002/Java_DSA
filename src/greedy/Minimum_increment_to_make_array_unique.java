/*
Minimum Increment to Make Array Unique

You are given an integer array nums. In one move, you can pick an index i where 0 <= i < nums.length and increment nums[i] by 1.

Return the minimum number of moves to make every value in nums unique.

The test cases are generated so that the answer fits in a 32-bit integer.

https://leetcode.com/problems/minimum-increment-to-make-array-unique/description/
*/

public int minIncrementForUnique(int[] nums) {
    Arrays.sort(nums);
    int moves=0;
    for(int n=nums.length, i=1;i<n;i++) {
        if(nums[i-1]>=nums[i]) {
            int next=nums[i-1]+1;
            moves+=next-nums[i];
            nums[i]=next;
        }
    }
    return moves;
}

void main() {
    int[] nums = new int[]{3, 2, 1, 2, 1, 7};
    IO.println(minIncrementForUnique(nums));
}