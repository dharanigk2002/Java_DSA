/*
Greatest Sum Divisible by Three

Given an integer array nums, return the maximum possible sum of elements of the array such that it is divisible by three.

https://leetcode.com/problems/greatest-sum-divisible-by-three/description/
*/

private static final int MIN=-1_000_000_000;
private Integer[][] dp;
private final int solve(int[] nums, int i, int sum) {
    if(dp[i][sum]!=null)
        return dp[i][sum];
    int n=nums.length;
    if(i==n)
        return dp[i][sum]=sum==0 ? 0 : MIN;
    int notPick=solve(nums, i+1, sum);
    int pick=nums[i]+solve(nums, i+1, (sum+nums[i])%3);
    return dp[i][sum]=Math.max(pick, notPick);
}

public int maxSumDivThree(int[] nums) {
    int n=nums.length;
    int[] dp=new int[3];
    Arrays.fill(dp, MIN);
    dp[0]=0;
    for(int i=n-1;i>=0;i--) {
        int[] curr=new int[3];
        for(int sum=0;sum<3;sum++) {
            int notPick=dp[sum];
            int pick=nums[i]+dp[(sum+nums[i])%3];
            curr[sum]=Math.max(pick, notPick);
        }
        dp=curr;
    }
    return dp[0];
}

void main() {
    int[] nums = new int[]{3, 6, 5, 1, 8};
    IO.println(maxSumDivThree(nums));
}