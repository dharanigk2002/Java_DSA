/*
Maximum Number of Items From Sale I

You are given a 2D integer array items, where items[i] = [factori, pricei] represents the ith item. You are also given an integer budget.

There are unlimited copies of each item available for purchase. You may buy any number of copies of any items such that the total cost of the purchased copies is at most budget.

After buying items, you may receive free copies according to the following rules:

For each item i that you bought at least one copy of, you receive one free copy of every item j such that j != i and factori divides factorj.
Buying multiple copies of the same item i does not give additional free copies through item i.
The same item j can be received multiple times for free if it is received from purchases of different item types.
Return the maximum total number of item copies you can obtain, including both purchased copies and free copies, while spending at most budget on purchased items.

https://leetcode.com/problems/maximum-number-of-items-from-sale-i/description/
*/

/*private Integer[][] dp;
    private final int solve(int[][] items, int[] copies, int n, int budget, int cheapest) {
        if(dp[n][budget]!=null)
            return dp[n][budget];
        if(n==0)
            return dp[n][budget]=budget/cheapest;
        int skip=solve(items, copies, n-1, budget, cheapest);
        int take=0;
        if(budget>=items[n-1][1])
            take=copies[n-1]+solve(items, copies, n-1, budget-items[n-1][1], cheapest);
        return dp[n][budget]=Math.max(take, skip);
    }*/

public int maximumSaleItems(int[][] items, int budget) {
    int n=items.length;
    int[] copies=new int[n];
    int cheapest=1500;
    for(int i=0;i<n;i++) {
        cheapest=Math.min(cheapest, items[i][1]);
        int copy=0;
        for(int j=0;j<n;j++)
            if(items[j][0]%items[i][0]==0)
                copy++;
        copies[i]=copy;
    }
    int[] dp=new int[budget+1];
    for(int b=cheapest;b<=budget;b++)
        dp[b]=b/cheapest;
    for(int i=1;i<=n;i++) {
        int[] next=new int[budget+1];
        for(int b=0;b<=budget;b++) {
            int skip=dp[b];
            int take=0;
            if(b>=items[i-1][1])
                take=copies[i-1]+dp[b-items[i-1][1]];
            next[b]=Math.max(take, skip);
        }
        dp=next;
    }
    return dp[budget];
}

void main() {
    int[][] items = new int[][]{{6, 2}, {2, 6}, {3, 4}};
    int budget = 9;
    IO.println(maximumSaleItems(items, budget));
}