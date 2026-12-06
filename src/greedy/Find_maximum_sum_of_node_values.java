/*
Find the Maximum Sum of Node Values

There exists an undirected tree with n nodes numbered 0 to n - 1. You are given a 0-indexed 2D integer array edges of length n - 1, where edges[i] = [ui, vi] indicates that there is an edge between nodes ui and vi in the tree. You are also given a positive integer k, and a 0-indexed array of non-negative integers nums of length n, where nums[i] represents the value of the node numbered i.

Alice wants the sum of values of tree nodes to be maximum, for which Alice can perform the following operation any number of times (including zero) on the tree:

Choose any edge [u, v] connecting the nodes u and v, and update their values as follows:
nums[u] = nums[u] XOR k
nums[v] = nums[v] XOR k
Return the maximum possible sum of the values Alice can achieve by performing the operation any number of times.

https://leetcode.com/problems/find-the-maximum-sum-of-node-values/description/
*/

public long maximumValueSum(int[] nums, int k, int[][] edges) {
    long result=0;
    int count=0, min=Integer.MAX_VALUE;
    for(int n:nums) {
        if(n>(n^k))
            result+=n;
        else {
            count++;
            result+=(n^k);
        }
        min=Math.min(min, Math.abs(n-(n^k)));
    }
    return count%2==0 ? result : result-min;
}

void main() {
    int[] nums = new int[]{1, 2, 1};
    int k = 3;
    int[][] edges = new int[][]{{0, 1}, {0, 2}};
    IO.println(maximumValueSum(nums, k, edges));
}