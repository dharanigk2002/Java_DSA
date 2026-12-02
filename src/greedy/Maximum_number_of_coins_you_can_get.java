/*
Maximum Number of Coins You Can Get

There are 3n piles of coins of varying size, you and your friends will take piles of coins as follows:

In each step, you will choose any 3 piles of coins (not necessarily consecutive).
Of your choice, Alice will pick the pile with the maximum number of coins.
You will pick the next pile with the maximum number of coins.
Your friend Bob will pick the last pile.
Repeat until there are no more piles of coins.
Given an array of integers piles where piles[i] is the number of coins in the ith pile.

Return the maximum number of coins that you can have.

https://leetcode.com/problems/maximum-number-of-coins-you-can-get/description/
*/

public int maxCoins(int[] piles) {
    int coins=0, n=piles.length;
    Arrays.sort(piles);
    for(int i=0;i<n/3;i++)
        coins+=piles[n-2-2*i];
    return coins;
}

void main() {
    int[] piles = new int[]{2, 4, 1, 2, 7, 8};
    IO.println(maxCoins(piles));
}